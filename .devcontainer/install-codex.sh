#!/bin/sh
set -eu
npm install --global --prefix "$HOME/.local" "@openai/codex@${CODEX_VERSION:-latest}"
"$HOME/.local/bin/codex" --version
