# Magin ID integration

Magin ID is the primary account sign-in in Settings; Continue with Google remains the secondary
option. This account session is separate from provider/model credentials. No local chat, provider,
assistant, or Room data is migrated or deleted. The Magin session is stored as an AES-GCM token in
`noBackupFilesDir` with an Android Keystore key. It does not replace the APK signing key. The patch
uses the already-installed `magin_id_email_bridge_v1` Supabase migration; do not reapply it.

## Google alternative

The Android Credential Manager flow needs the public Google Web client ID that is already allowed by
the `maginx-auth` edge function's `MX_GOOGLE_CLIENT_IDS` setting. CI reads it from the optional
`MAGIN_GOOGLE_WEB_CLIENT_ID` Actions secret and passes it as a Gradle environment property. It is a
public client ID, not a client secret. If absent, the UI explains Google sign-in is unconfigured.

## Email verification and recovery release gate

The app's signup/link/recovery flow enters a one-time numeric email code returned by Supabase Auth.
At integration time, Supabase has email confirmation enabled, signup enabled, and auto-confirmation
disabled. Its current confirmation and recovery templates use `{{ .ConfirmationURL }}` rather than
`{{ .Token }}`, and no custom SMTP host is configured. Those templates do not match the app's
code-entry flow, so successful recovery email delivery has **not** been end-to-end verified. The
built-in mailer may also restrict recipients/rate.

Before production use, configure a production SMTP provider and adjust the shared Supabase
confirmation and recovery templates to deliver `{{ .Token }}`. Review the effect on other Supabase
Auth clients first; do not disable email confirmation or change owner/Google auth. Then run controlled
account tests for signup, invalid/expired OTP, legacy account linking, reset for a previously linked
account, session revocation, and cross-device sign-in. No SMTP credentials or shared Auth templates
were changed by this integration.
