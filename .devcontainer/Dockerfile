FROM mcr.microsoft.com/devcontainers/base:ubuntu-24.04

ARG GRADLE_VERSION=8.10.2
RUN apt-get update \
    && apt-get install -y --no-install-recommends ca-certificates curl git openssh-client unzip openjdk-21-jdk-headless \
    && rm -rf /var/lib/apt/lists/* \
    && curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -o /tmp/gradle.zip \
    && curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip.sha256" -o /tmp/gradle.sha256 \
    && echo "$(cat /tmp/gradle.sha256)  /tmp/gradle.zip" | sha256sum -c - \
    && unzip -q /tmp/gradle.zip -d /opt \
    && ln -s "/opt/gradle-${GRADLE_VERSION}/bin/gradle" /usr/local/bin/gradle \
    && rm /tmp/gradle.zip /tmp/gradle.sha256
