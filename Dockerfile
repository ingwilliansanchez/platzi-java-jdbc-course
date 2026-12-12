FROM eclipse-temurin:21-jdk

ARG APP_USER_UID=1000

RUN apt-get update \
    && apt-get install -y --no-install-recommends git git-flow maven \
    && rm -rf /var/lib/apt/lists/*

RUN useradd --non-unique --uid "${APP_USER_UID}" --user-group --create-home --shell /bin/bash wsanchez \
    && mkdir -p /workspaces \
    && chown wsanchez:wsanchez /home/wsanchez /workspaces

USER wsanchez

RUN git config --global user.email "ing.williansanchez@gmail.com" \
    && git config --global user.name "Willian Sanchez 🐋"

WORKDIR /workspaces

CMD ["/bin/sh"]
