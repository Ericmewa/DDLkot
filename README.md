# Diplomats Drycleaners and Laundry

This workspace contains a native Android app and a Node.js backend for Diplomats Drycleaners and Laundry.

## Workspace structure

- `android/` - Kotlin + Jetpack Compose Android application intended for Google Play App Bundle (`.aab`) release builds.
- `backend/` - Express API for authentication, orders, ratings, reporting, MongoDB Atlas integration, and invoice emails with Nodemailer.
- `.github/copilot-instructions.md` - Workspace execution checklist.

## Product scope included in this scaffold

- Customer, admin, and super admin roles.
- First-run onboarding with three rotating slides.
- Role-specific sidebar dashboard experience in the Android app.
- Customer service catalog and order flow.
- Admin invoice sending and order status updates.
- Super admin admin-management, ratings access, and reporting endpoints.
- Invoice and ready-for-pickup email templates.

## Backend setup

1. Open `backend/.env.example` and copy it to `backend/.env`.
2. Fill in your MongoDB Atlas connection string, JWT secret, and Gmail SMTP credentials.
3. Install dependencies:

```bash
cd backend
npm install
```

4. Start the API:

```bash
npm run dev
```

The API defaults to `http://localhost:4000`.

## Android setup

1. Open the `android` folder in Android Studio.
2. Use JDK 17 or newer for Android Gradle Plugin 8.x.
3. Start the backend locally before testing login or registration:

```bash
cd backend
npm run dev
```

4. The debug Android build points to `http://10.0.2.2:4000/api`, which works from the Android emulator to your local machine.
5. Replace placeholder onboarding visuals with your real laundromat images later.
4. Build a release App Bundle from Android Studio:

```text
Build > Generate Signed Bundle / APK > Android App Bundle
```

5. Upload the generated `.aab` file to Google Play Console.

## Play Console emphasis

- The Android module is structured for a signed release bundle workflow.
- Add your release keystore in Android Studio before generating the final `.aab`.
- Replace placeholder package identifiers and signing config values with your production values before release.
- Replace the release `API_BASE_URL` in `android/app/build.gradle.kts` with your deployed backend URL before publishing.

## Default business contacts

- Phone: `0758953075`
- Phone: `0720871726`
- Email: `diplomatsdrycleaners@gmail.com`

## Current environment note

The backend can be installed and run in this workspace now. Android compilation is scaffolded but not fully validated here yet because this machine currently exposes Java 8 and no Gradle wrapper has been generated yet. Android Studio with JDK 17 will handle the remaining sync and bundle generation steps cleanly.
