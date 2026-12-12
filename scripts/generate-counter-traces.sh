#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
dir=examples/01-counter/traces
mkdir -p "$dir"
rm -f "$dir"/out*.itf.json
npx --no-install quint run examples/01-counter/spec/counter.qnt \
  --invariant=bounded --mbt --max-samples=50 --n-traces=10 \
  --max-steps=20 --out-itf="$dir/out.itf.json"
