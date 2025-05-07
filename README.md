# Resident parking (Android, Kotlin)

Compares a live capture with one reference photo for the resident and says pass or fail, with the reason.

## When to use this

- Residents confirm themselves at a barrier kiosk when plate reading alone is not enough.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

1. Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
2. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
3. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
4. Plug in an arm64 phone and run the `app` configuration.
5. Pick a reference photo and a live photo; the result shows up under the buttons.

## Under the hood

Both images go through `FaceDetector.detect`, each must contain exactly one face, the live one has to clear the liveness limit, and then the two templates are compared with `FaceDetector.similarity`. Liveness is checked before the match on purpose, so a spoof never gets a similarity score.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
