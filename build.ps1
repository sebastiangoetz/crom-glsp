param(
    [string]$target = ""
)

$SERVER_DIR = "server"
$CLIENT_DIR = "client"

function Invoke-BuildServer {
    Write-Host "Building server..."
    Push-Location $SERVER_DIR
    mvn --batch-mode clean verify
    if ($LASTEXITCODE -ne 0) {
        Pop-Location
        exit $LASTEXITCODE
    }
    Pop-Location
}

function Invoke-BuildClient {
    Write-Host "Building client..."
    Push-Location $CLIENT_DIR
    $previousSkipDownload = $env:PUPPETEER_SKIP_DOWNLOAD
    $env:PUPPETEER_SKIP_DOWNLOAD = "true"
    yarn install --ignore-scripts
    $exitCode = $LASTEXITCODE

    if ($exitCode -eq 0) {
        $bindingFile = Join-Path (Get-Location) "node_modules\node-pty\binding.gyp"
        if (Test-Path $bindingFile) {
            $binding = Get-Content -Raw $bindingFile
            $binding = $binding -replace "        'msvs_configuration_attributes': \{\s*'SpectreMitigation': 'Spectre'\s*\},\s*", ""
            Set-Content -NoNewline -Path $bindingFile -Value $binding

            Push-Location "node_modules\node-pty"
            node "..\node-gyp\bin\node-gyp.js" rebuild
            $exitCode = $LASTEXITCODE
            Pop-Location
        }

        $ripgrepFile = Join-Path (Get-Location) "node_modules\@vscode\ripgrep\lib\postinstall.js"
        if ($exitCode -eq 0 -and (Test-Path $ripgrepFile)) {
            node $ripgrepFile
            $exitCode = $LASTEXITCODE
        }

        foreach ($nativePackage in @("drivelist", "keytar")) {
            if ($exitCode -eq 0) {
                $nativeDirectory = Join-Path (Get-Location) "node_modules\$nativePackage"
                if (Test-Path (Join-Path $nativeDirectory "binding.gyp")) {
                    Push-Location $nativeDirectory
                    node "..\node-gyp\bin\node-gyp.js" rebuild
                    $exitCode = $LASTEXITCODE
                    Pop-Location
                }
            }
        }
    }

    if ($exitCode -eq 0) {
        yarn build
        $exitCode = $LASTEXITCODE
    }

    $env:PUPPETEER_SKIP_DOWNLOAD = $previousSkipDownload
    if ($exitCode -ne 0) {
        Pop-Location
        exit $exitCode
    }
    Pop-Location
}

function Invoke-CleanServer {
    Write-Host "Cleaning server..."
    Push-Location $SERVER_DIR
    mvn clean
    Pop-Location
}

function Invoke-CleanClient {
    Write-Host "Cleaning client..."
    Push-Location $CLIENT_DIR
    yarn clean
    Pop-Location
}

switch ($target) {
    "server" {
        Invoke-BuildServer
    }
    "client" {
        Invoke-BuildClient
    }
    "clean" {
        Invoke-CleanServer
        Invoke-CleanClient
    }
    "" {
        Invoke-BuildServer
        Invoke-BuildClient
    }
    default {
        Write-Host "Usage: .\build.ps1 [server|client|clean]"
        exit 1
    }
}