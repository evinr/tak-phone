# TAK Phone branding + wizard patchsets

Generated Sun May  3 11:24:06 AM PDT 2026 from `~/20260421/`.

## Contents

```
20260503/
├── apply-all.sh                           # Calls both apply.sh in order
├── branding/
│   ├── apply.sh
│   ├── branding-setupwizard2.diff         # grapheneos_icon.xml → bitmap wrapper
│   ├── branding-frameworks-base.diff      # wallpaper PNG binary markers
│   └── binaries/                          # PNGs + bootanimation.zip placed verbatim
└── wizard/
    ├── apply.sh
    ├── wizard-setupwizard2.diff           # biometrics skip, location force-on, finish layout
    ├── wizard-setupwizard2-new-files.diff # TakPhoneAcknowledgmentActivity + layout
    └── wizard-settings.diff              # hide location toggle in Settings
```

## What's in each

**branding/** — wallpaper (TAK Phone logo on #1a1a1a), setup wizard logo,
boot animation zip, grapheneos_icon.xml repointed to bitmap.

**wizard/** — SecurityActions.kt skips biometric enrollment,
LocationActivity.kt force-enables HIGH_ACCURACY and auto-advances,
finish screen layout adds TAK Phone logo, TakPhoneAcknowledgmentActivity added,
Settings location preference hidden in both top_level XML variants.

## Apply order

Branding first, wizard second.

```bash
./apply-all.sh ~/path/to/fresh-tree
```
