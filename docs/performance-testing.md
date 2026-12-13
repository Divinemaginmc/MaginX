# MaginX performance builds and profiling

## Installable optimized APK

The `githubPerf` variant is a release-derived, minified/R8-optimized build with resource shrinking,
release C/C++ compilation, `debuggable=false`, and `jniDebuggable=false`. Its application ID is
`com.maginx.agent.perf`, so it installs beside the production app and cannot overwrite or receive
production updates. Do not change that suffix to the production ID: the perf APK has a separate
signing identity by design.

The build reuses `proguard-android-optimize.txt` and the app keep rules, including serialization and
JNI entry points. The production `release` variant keeps its existing readable class names; only the
perf build allows obfuscation. Debug-only Android tooling is not packaged into this variant. Existing
Baseline and Startup Profile artifacts under `app/src/main/generated/baselineProfiles` are merged
into the app and used by the optimized variant.

### Signing

Perf APKs must always use one persistent, non-production test keystore. Never use the production
release key or generate a new key per CI run. The keystore and passwords are not checked into Git.

For CI, add these repository Actions secrets, all for the same dedicated test key:

- `PERF_KEYSTORE_BASE64` — base64 of the JKS/PKCS12 keystore file
- `PERF_KEYSTORE_PASSWORD`
- `PERF_KEY_ALIAS`
- `PERF_KEY_PASSWORD`

The workflow fails closed if any secret is missing. Generate the keystore on a trusted workstation,
back it up securely, and store the encoded file and passwords directly in GitHub's Actions secret
settings. Do not paste credentials into issues, logs, or chat. The workflow assembles an ARM64 APK,
checks the package ID/debuggable flag/R8 mapping/Baseline Profile/signature, updates the rolling
`maginx-perf-test` prerelease assets, and uploads a 30-day Actions artifact. Download the rolling
APK from `https://github.com/Divinemaginmc/MaginX/releases/download/maginx-perf-test/MaginX-performance-arm64-v8a.apk`.
The APK installs directly with `adb install` and updates prior perf builds only when they were signed
with that same persistent test key.

For local builds, keep the test key outside the repository and put only these local (ignored)
properties in `local.properties`:

```properties
perfStoreFile=/absolute/path/to/perf-test.keystore
perfStorePassword=...
perfKeyAlias=...
perfKeyPassword=...
```

Then run `./gradlew assembleGithubPerf`. To build only ARM64 use the generated
`*-arm64-v8a-perf.apk`; do not use the universal APK for device performance measurements.

## Macrobenchmark

The repository includes generated Baseline and Startup Profiles plus a Macrobenchmark module. Run
benchmarks on a physical Android device, not an emulator, and keep the device model, Android version,
battery/thermal state, and compilation mode with the results. For cold-start comparisons:

```sh
./gradlew :app:baselineprofile:connectedBenchmarkReleaseAndroidTest
```

The existing benchmark compares `CompilationMode.None()` with
`CompilationMode.Partial(BaselineProfileMode.Require)` over repeated cold launches and emits
`StartupTimingMetric` results/system traces. Profile generation uses the connected-device task
`./gradlew :app:generateReleaseBaselineProfile`; review the generated profile diff before committing
it. Startup profiles affect dex layout and should be regenerated only from representative user flows.

Macrobenchmarking, Perfetto tracing, and 4GB-device runtime comparisons require a connected physical
device and cannot be truthfully reported from CI's build-only runner. Capture cold and warm starts,
scroll/frame timing, memory/GC, and battery/thermal conditions on representative hardware before
claiming a measured performance improvement. This build pipeline produces the optimized installable
test artifact; it does not simulate performance or media workloads.
