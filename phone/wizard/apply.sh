#!/usr/bin/env bash
# Apply the wizard patchset to a fresh GrapheneOS tree.
# Apply AFTER the branding patchset.
set -euo pipefail
TREE="${1:?usage: $0 /path/to/tree}"
HERE="$(cd "$(dirname "$0")" && pwd)"

echo "==> Applying SetupWizard2 wizard diff…"
cd "$TREE/packages/apps/SetupWizard2"
git apply --3way "$HERE/wizard-setupwizard2.diff" || {
    echo "Auto-apply failed for SetupWizard2. Review and apply by hand."
    exit 1
}

echo "==> Adding new SetupWizard2 files…"
git apply --3way "$HERE/wizard-setupwizard2-new-files.diff" || {
    echo "Auto-apply failed for new files. Copy them manually from the diff."
    exit 1
}

echo "==> Applying Settings diff (hide location toggle)…"
cd "$TREE/packages/apps/Settings"
git apply --3way "$HERE/wizard-settings.diff" || {
    echo "Auto-apply failed for Settings. Review and apply by hand."
    exit 1
}

echo "==> Done. Wizard patchset applied."
