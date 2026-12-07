# xpersei-patches

[![Add to Reseam](.github/assets/add-to-reseam.svg)](https://reseam.app/add/?url=https%3A%2F%2Fgithub.com%2FxPersei%2Freseam-patches)

Personal patches for [Reseam](https://reseam.app), built from the official [patches template](https://github.com/Reseam/patches-template).

## Patches

<!-- patches:start -->

### `com.instagram.android` 453.0.0.57.79

| Patch | What it does |
|---|---|
| Hide comment buttons | Hides the comment button in the Home feed and in Reels. Enable the official "Fix signature check" patch too, or the app will not start. |

<!-- patches:end -->

## How it works

`Hide comment buttons` (Instagram 453.0.0.57.79) edits no views. It sets the flags Instagram already uses to leave the button out:

- Reels: `ClipsViewerConfig.hideCommentButton = true`, which sends the action rail down its own `getCommentButtonAndCount: HIDDEN` path.
- Home feed: `isCommentsEnabled = false` in the feed UFI config, the state Instagram shows for posts with comments turned off.

It does not declare a dependency on the official bundle. Apply it together with the official Instagram patches, and keep **Fix signature check** enabled: without it the re-signed app does not start.

## Build and release

The workflow in `.github/workflows/release.yml` builds, signs and publishes the bundle on every `v*` tag. It needs the repository secret `BUNDLE_SIGNING_KEY_B64` (the base64 of a key made with `reseam bundle keygen`).

## License

AGPL-3.0-or-later.
