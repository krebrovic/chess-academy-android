# Build the APK using only your phone

This project can be compiled by GitHub Actions. GitHub is used only as a temporary build machine; the installed app itself is designed to run offline.

## 1. Create a GitHub repository

1. Open https://github.com in your phone browser and sign in (or create an account).
2. Create a new repository. A name such as `chess-academy-android` is fine. Choose **Private** if you want the source private.
3. In the new repository, use **Add file → Upload files** and upload `chess-academy-android-starter.zip` from your phone. Commit the upload to the `main` branch.

## 2. Add the build workflow

1. In the repository, choose **Add file → Create new file**.
2. Enter this exact filename: `.github/workflows/build-apk.yml`
3. Paste the contents of the companion `build-apk.yml` file (or download/open it from the project ZIP and copy its contents).
4. Commit the new file to `main`.

The workflow should start automatically after the commit. You can also open the **Actions** tab, choose **Build Android APK**, and tap **Run workflow**.

## 3. Download and install

1. Open the completed run under the **Actions** tab.
2. In **Artifacts**, tap `chess-academy-debug-apk` to download the ZIP artifact.
3. Open the downloaded artifact ZIP and extract `app-debug.apk`.
4. Tap the APK to install. Android may ask you to allow your browser or file manager to install unknown apps; allow it for that installation, then install.

## Notes

- The first build downloads Android/Gradle dependencies, so it needs internet access and can take a few minutes.
- The app itself does not need internet to run.
- This is an early starter build, not the complete chess tutor yet. The current scope and limitations are documented in `README.md`.
