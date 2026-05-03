#!/usr/bin/env bash
# Apply the branding patchset to a fresh GrapheneOS tree.
# Usage: ./apply.sh /path/to/tree
set -euo pipefail
TREE="${1:?usage: $0 /path/to/tree}"
HERE="$(cd "$(dirname "$0")" && pwd)"

test -d "$TREE/build/make" || { echo "$TREE doesn't look like a GrapheneOS tree"; exit 1; }

echo "==> Copying binary assets…"
cp -rv "$HERE/binaries/." "$TREE/"

echo "==> Applying SetupWizard2 branding diff…"
cd "$TREE/packages/apps/SetupWizard2"
git apply --3way "$HERE/branding-setupwizard2.diff" || {
    echo "Auto-apply failed for SetupWizard2. Review and apply by hand."
    exit 1
}

echo "==> Wallpaper PNGs are binary — copied directly (no diff needed)."
echo "==> Done. Branding patchset applied."
