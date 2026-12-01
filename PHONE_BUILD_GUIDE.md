# Build from your phone using GitHub Actions

This project can be built in the cloud from a phone browser. You need a GitHub account.

1. In Chrome, open github.com and sign in (or create an account).
2. Create a new repository. A private repository is fine.
3. Upload the contents of this project folder to the repository. Include the hidden `.github` folder and its `workflows/build-apk.yml` file.
4. Open the repository's Actions tab.
5. Select "Build Martin Keyboard APK", then choose "Run workflow".
6. When the run finishes, open it and download the `martin-keyboard-debug-apk` artifact.
7. Extract the downloaded artifact ZIP. It contains `app-debug.apk`.
8. Open the APK on your phone and follow Android's install prompts. You may need to allow Chrome or Files to install unknown apps.
9. Enable it in Settings > General management > Keyboard list and default.

Important: This is only an early prototype. It currently has basic key entry and an enlarged spacebar. Prediction, swipe typing, autocorrect, toolbar functions, voice, clipboard integration, and theme customization are not implemented yet. Do not use it as your everyday keyboard until those features and its layout have been tested.
