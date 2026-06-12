FROM mcr.microsoft.com/devcontainers/java:25

ARG USERNAME=hostuser
ENV USERNAME=$USERNAME
ARG USER_UID=501
ARG USER_GID=20

USER root

# groupadd --gid $USER_GID $USERNAME \
# Configure user, install Maven and any other dependencies / tools
RUN useradd --uid $USER_UID --gid $USER_GID -s /usr/bin/bash -m $USERNAME \
    && apt-get update && \
    apt-get install -y maven

USER $USERNAME
