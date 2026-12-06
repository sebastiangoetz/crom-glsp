#!/bin/bash

set -euo pipefail

IMAGE="crom-glsp-app:latest"
CONTAINER="crom-glsp-app"
VOLUME_NAME="crom_workspace"

echo "Checking for image $IMAGE..."
if ! docker image inspect "$IMAGE" >/dev/null 2>&1; then
  echo "Image not found. Building $IMAGE..."
  docker build -t "$IMAGE" .
fi

# Ensure named Docker volume exists
if ! docker volume inspect "$VOLUME_NAME" >/dev/null 2>&1; then
  echo "Creating Docker volume $VOLUME_NAME..."
  docker volume create "$VOLUME_NAME" >/dev/null
fi

# Remove existing container if present
if docker ps -a --format '{{.Names}}' | grep -xq "$CONTAINER"; then
  echo "Removing existing container $CONTAINER..."
  docker rm -f "$CONTAINER"
fi

echo "Starting container $CONTAINER..."
docker run -d \
  --name "$CONTAINER" \
  -p 3000:3000 \
  --mount type=volume,source="$VOLUME_NAME",target=/app/client/workspace \
  --restart unless-stopped \
  "$IMAGE"

echo "Container $CONTAINER started."