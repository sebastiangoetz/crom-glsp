$image = 'crom-glsp-app:latest'
$containerName = 'crom-glsp-app'

Write-Output "Checking for image $image..."
$imageId = (& docker images -q $image) 2>$null

if (-not $imageId) {
    Write-Output "Image not found. Building $image from Dockerfile..."
    docker build -t $image .
    if ($LASTEXITCODE -ne 0) {
        Write-Error "Docker build failed."
        exit 1
    }
}

# Use a named Docker volume (persists across sessions and easier to manage)
$volumeName = 'crom_workspace'
$volExists = (& docker volume ls -q --filter "name=^${volumeName}$") 2>$null
if (-not $volExists) {
    Write-Output "Creating Docker volume $volumeName..."
    docker volume create $volumeName | Out-Null
}

# Remove existing container if present
$existing = docker ps -a --filter "name=^/${containerName}$" --format "{{.ID}}"
if ($existing) {
    Write-Output "Removing existing container $containerName..."
    docker rm -f $containerName | Out-Null
}

Write-Output "Starting container $containerName..."
docker run -d `
    --name $containerName `
    -p 3000:3000 `
    --mount type=volume,source="${volumeName}",target=/app/client/workspace `
    --restart unless-stopped `
    $image

if ($LASTEXITCODE -eq 0) {
    Write-Output "Container $containerName started."
} else {
    Write-Error "Failed to start container."
    exit 1
}