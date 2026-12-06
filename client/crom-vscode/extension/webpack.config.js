'use strict';

const path = require('path');
const CopyPlugin = require('copy-webpack-plugin');
const serverModule = path.resolve(__dirname, '..', '..', '..', 'server', 'crom.glsp');

/**@type {import('webpack').Configuration}*/
const config = {
    target: 'node',

    entry: path.resolve(__dirname, 'src/crom-extension.ts'),
    output: {
        path: path.resolve(__dirname, 'dist'),
        filename: 'crom-extension.js',
        libraryTarget: 'commonjs2'
    },
    devtool: 'source-map',
    externals: {
        vscode: 'commonjs vscode'
    },
    mode: 'development',
    resolve: {
        extensions: ['.ts', '.js']
    },
    module: {
        rules: [
            {
                test: /\.ts$/,
                exclude: /node_modules/,
                use: [
                    {
                        loader: 'ts-loader'
                    }
                ]
            },
            {
                test: /\.css$/,
                use: [
                    'style-loader',
                    'css-loader'
                ]
            }
        ]
    },
    plugins: [
        new CopyPlugin({
            patterns: [
                {
                    from: path.resolve(__dirname, '..', 'webview', 'dist'),
                    to: path.resolve(__dirname, 'dist')
                },
                {
                    from: path.resolve(serverModule, 'target', 'crom.glsp-0.0.4-glsp.jar'),
                    to: path.resolve(__dirname, 'dist', 'crom-0.0.4-glsp.jar')
                }
            ]
        })
    ],
    ignoreWarnings: [/Can't resolve .* in '.*ws\/lib'/],
    performance: {
        hints: false
    }
};

module.exports = config;
