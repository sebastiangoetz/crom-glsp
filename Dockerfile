# Set build arguments for versions
ARG NODE_VERSION=20
ARG JAVA_PACKAGE=openjdk21

FROM node:${NODE_VERSION}-alpine AS setup

# Set build arguments again after FROM (Dockerfile scoping)
ARG NODE_VERSION
ARG JAVA_PACKAGE


# Install dependencies
# Install basic tools
RUN apk add --no-cache  \
    bash ca-certificates curl git gnupg make openssh

# Install build tools
RUN apk add --no-cache  \
    build-base fontconfig fzf gcc g++ libx11-dev libxkbfile-dev libsecret-dev pkgconfig ripgrep rsync ttf-dejavu

# Install Java and Maven
RUN apk add --no-cache  \
    ${JAVA_PACKAGE} maven
ENV JAVA_HOME="/usr/lib/jvm/default-jvm/"
ENV PATH=$JAVA_HOME/bin:$PATH

# Install Python
RUN apk add --no-cache  \
    python3 py3-pip py3-setuptools py3-distutils-extra

# Install lerna
RUN npm install -g lerna

# Copy files
COPY server /app/server
COPY client /app/client

# Ensure workspace exists and is writable so the mounted volume is usable
RUN mkdir -p /app/client/workspace && chmod 0777 /app/client/workspace

# Build the GLSP server
FROM setup AS build-server
WORKDIR /app/server
RUN mvn --batch-mode clean verify

# Build the GLSP client
FROM build-server AS build-client
WORKDIR /app/client
RUN yarn cache clean
RUN yarn

# Run the GLSP application
FROM build-client AS run

ENV NODE_ENV=development
EXPOSE 3000

ENTRYPOINT ["node", "/app/client/crom-theia/crom-browser-app/lib/backend/main.js"]

CMD ["--hostname=0.0.0.0", "--port=3000", "--no-cluster", "--GLSP_SERVER_PORT=5007", "--root-dir=/app/client/workspace"]
