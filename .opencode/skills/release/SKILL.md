---
name: release
description: Publish a new BetterBose version as a GitHub release with a signed APK.
---

1. Bump `versionCode` (+1) and `versionName` in `app/build.gradle.kts`. Commit `chore(release): vX.Y.Z`.
2. Push to main, then build on the Mac (never on the VPS, skill `mobile-build`):
   `macbuild release --app bose-control --wait`. It builds origin/main signed with the release key
   (macbuild checks the signing SHA-1). Output: `app/build/outputs/apk/release/app-release.apk`
   (also `/var/lib/macbuild/artifacts/<id>/betterbose-release.apk`). Optional check:
   `apksigner verify --print-certs app/build/outputs/apk/release/app-release.apk`
   SHA-256 digest must be `8fc417360cb0402ca415ae776f0f87f22d2b1c7f1b6f179a540b93f0559311a5`.
3. Then:
   ```sh
   cp app/build/outputs/apk/release/app-release.apk BetterBose-X.Y.Z.apk
   gh release create vX.Y.Z BetterBose-X.Y.Z.apk --title "BetterBose X.Y.Z" --notes "<what changed, 3-5 short bullets>"
   ```
4. Install it on a device and open it once before announcing.
