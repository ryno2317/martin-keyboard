# Martin Keyboard — starter build

This is the first functional Android IME prototype for the Galaxy S23+.

## What is included
- Android Input Method Service, so it can be selected as a system keyboard.
- Familiar QWERTY layout and compact overall footprint.
- Extra-wide spacebar with a slightly expanded touch target.
- Basic letter entry, backspace, comma, period, and return.
- Simple toolbar placeholder.

## Important limitations in this first prototype
This is a starting build, not yet a SwiftKey replacement. Prediction, autocorrect, swipe typing,
clipboard access, voice input, emoji panel, translation, theme editor, and saved themes still need
to be implemented and tested. The toolbar items are placeholders. The current spacebar hit area
is enlarged upward, but the full keyboard geometry needs device testing.

## Build
Open this folder in Android Studio (recent version), allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s).

## Enable on the phone
Install the generated APK. On the phone go to Settings > General management > Keyboard list and default.
Enable Martin Keyboard, then choose it under Default keyboard. Android will show the standard
system warning for any third-party keyboard; review it before enabling.

## Privacy direction
The intended design is on-device typing and prediction. Do not add network transmission of typed
text. A production release should include a clear privacy policy and a settings screen.
