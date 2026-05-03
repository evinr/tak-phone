# TAK Phone Manager — OSS reference build

An ATAK CIV plugin that adds an operator drop-down pane for managing
"TAK Phone" devices — a custom Android phone running a sovereign capture
& comms stack. From the pane, an operator browses tracked phones,
inspects per-phone status, opens chat / video / RF audit affordances,
and configures provisioning settings.

**This open-source repository is a UI reference implementation.** The
business-logic layer — CoT wire formats for TAK Phone integration,
capture session orchestration, registry population, RTSP URL
construction, and provisioning protocol — is intentionally stubbed.
See the closed-source companion build for full functionality.

## What's here

- **Operator pane drop-down** with a tab strip, phones list, phone
  detail layout, and provisioning view.
- **TAK Server connection card** that reflects live ATAK SDK state via
  `TAKServerListener`.
- **Tailscale token entry**, **wipe-server** and **install-via-USB**
  buttons (UI only — actions toast `"Not implemented in OSS build"`).

## What's stubbed

| Component | OSS behavior |
|---|---|
| `TakPhoneCotHandler` (registers against `<takphone>` detail) | Returns `IGNORE` |
| `GeoChatCotHandler` (registers against `<__chat>`) | Returns `IGNORE` |
| `CaptureAuditCotHandler` (registers against `<takphoneCapture>`) | Returns `IGNORE` |
| `RfSurveyCotHandler` (registers against `<rfsurvey>`) | Returns `IGNORE` |
| `CaptureRequestBuilder.buildCaptureRequest(...)` | Throws `UnsupportedOperationException` |
| `GeoChatBuilder.buildDirectedGeoChat(...)` | Throws `UnsupportedOperationException` |
| `RfSurveyRequestBuilder.buildRfSurveyRequest(...)` | Throws `UnsupportedOperationException` |
| `AtakVideoLauncher.launch(...)` | Toast + log only |
| `MockPhoneSpawner.spawn / clear / scheduleMockReply` | No-op |
| `TakPhoneRegistry`, `CaptureSessionStore`, `CaptureAuditStore`, `ChatThreadStore`, `RfSurveyStore` | All mutations no-op; queries return `null` / empty |
| Operator-pane action buttons (Send, Request Video/Audio, Stop, Ping, RF Audit, Wipe, Install) | Toast `"Not implemented in OSS build"` |

## Architecture (high-level)

```
+--------------------------------------------------+
| ATAK process                                     |
|  +--------------------------------------------+  |
|  | PhoneManagePlugin (IPlugin)                |  |
|  |   -> ToolbarItem -> SHOW_OPERATOR_PANE     |  |
|  |   -> PhoneManageMapComponent.onCreate      |  |
|  +-----+--------------------------------------+  |
|        |                                         |
|        v                                         |
|  +--------------------------------------------+  |
|  | OperatorPaneDropDownReceiver               |  |
|  |   - tab strip (Phones / Provisioning)      |  |
|  |   - phones list (empty in OSS)             |  |
|  |   - phone detail (unreachable in OSS)      |  |
|  |   - provisioning (server / tailscale /     |  |
|  |     wipe / install)                        |  |
|  +--------------------------------------------+  |
|                                                  |
|   [closed-source build also wires:               |
|     CotDetailHandlers + ITEM_CLICK listener      |
|     + per-store BroadcastReceivers]              |
+--------------------------------------------------+
```

## Project structure

```
TakPhoneManager-OSS/
├── app/
│   ├── build.gradle               # AGP 8.13, compileSdk 36, Java 17
│   └── src/main/
│       ├── AndroidManifest.xml    # ATAK plugin discovery
│       ├── assets/plugin.xml      # gov.tak.api.plugin.IPlugin extension
│       ├── java/com/spicycorp/phonemanage/
│       │   ├── PhoneManagePlugin.java
│       │   ├── PhoneManageMapComponent.java
│       │   ├── core/              # all stubbed (see table above)
│       │   └── ui/
│       │       └── OperatorPaneDropDownReceiver.java
│       └── res/                   # layouts, drawables, colors, strings
├── build.gradle
├── settings.gradle
├── build.sh                       # convenience wrapper around gradle
├── gradle.properties
└── README.md  LICENSE  NOTICE
```

## Build

Requires:
- Java 17
- Android SDK with platform 36 + build-tools
- ATAK SDK 5.6.0 plus the `atak-gradle-takdev` plugin jar at
  `../../atak-gradle-takdev.jar` (or set `takrepo.url` in
  `local.properties` to your ATAK gov repo)

```bash
./build.sh
```

The signed civ-release APK is written to
`app/build/outputs/apk/civ/release/`.

## Install side-by-side with the closed build

The OSS build's `applicationId` is `com.spicycorp.phonemanage.oss.plugin`,
distinct from the closed-source `com.spicycorp.phonemanage.plugin`, so
both APKs can coexist on the same device for visual comparison.

```bash
adb install -r app/build/outputs/apk/civ/release/ATAK-Plugin-TakPhoneManager-OSS-*.apk
```

## License

Apache-2.0. See `LICENSE` and `NOTICE`.
