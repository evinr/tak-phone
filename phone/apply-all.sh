#!/usr/bin/env bash
# Apply both patchsets in order. Order matters: branding first.
set -euo pipefail
TREE="${1:?usage: $0 /path/to/tree}"
HERE="$(cd "$(dirname "$0")" && pwd)"

"$HERE/branding/apply.sh" "$TREE"
"$HERE/wizard/apply.sh" "$TREE"
echo "==> All patchsets applied to $TREE"
