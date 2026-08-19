# Senior Automation Engineer Technical Assessment

Maintainable Java automation for the Zippopotam.us API and the Wikipedia Android application.

## Coverage

- REST API: positive, negative, data-driven, contract, geographic-boundary, response-time, and repeatability checks.
- Mobile: search, open, save to a uniquely named reading list, duplicate prevention, remove, and absence verification.
- Cucumber BDD, AssertJ assertions, screenshots and page source on mobile failure.
- Cucumber HTML/JSON plus Allure results.
- GitHub Actions for the API suite.
- Optional parallel API execution.

## Technology

Java 17, Maven, Cucumber 7, TestNG, REST Assured, Appium Java Client, UiAutomator2, AssertJ, and Allure.

## Prerequisites

### For all tests

1. Install JDK 17 and Maven 3.9+.
2. Confirm:

   ```bash
   java -version
   mvn -version
   ```

### Additional Android prerequisites

1. Install Android Studio and an Android SDK.
2. Create and start an emulator (Android 11 or newer is recommended), or connect a device with USB debugging.
3. Install Node.js 20+ and Appium 2:

   ```bash
   npm install -g appium
   appium driver install uiautomator2
   appium driver doctor uiautomator2
   ```

4. Install the current Wikipedia application (`org.wikipedia`) from Google Play, or download an APK and provide its path through `APP_PATH`.
5. Set the emulator/device language to English. Disable animations for more deterministic UI execution if desired.
6. Start Appium in a separate terminal:

   ```bash
   appium
   ```

## Run the tests

Clone the repository and run commands from its root.

### API only

```bash
mvn clean test -Papi
```

### API in parallel (bonus)

```bash
mvn clean test -Pparallel-api
```

### Mobile only

Using an already installed Wikipedia app:

```bash
PLATFORM_NAME=Android \
DEVICE_NAME="Pixel_7_API_35" \
DEVICE_UDID=emulator-5554 \
APPIUM_URL=http://127.0.0.1:4723 \
mvn clean test -Pmobile
```

Using a local APK:

```bash
APP_PATH=/absolute/path/to/wikipedia.apk \
DEVICE_NAME="Pixel_7_API_35" \
DEVICE_UDID=emulator-5554 \
mvn clean test -Pmobile
```

The same settings may be passed as Java system properties, for example `-Ddevice.udid=emulator-5554`.

| Environment variable | Default | Purpose |
| --- | --- | --- |
| `API_BASE_URL` | `https://api.zippopotam.us` | API environment override |
| `PLATFORM_NAME` | `Android` | Mobile platform |
| `DEVICE_NAME` | `Android Emulator` | Appium device name |
| `DEVICE_UDID` | empty | Specific connected device |
| `APPIUM_URL` | `http://127.0.0.1:4723` | Appium server URL |
| `APP_PATH` | empty | Optional APK path |
| `WAIT_SECONDS` | `20` | Explicit-wait timeout |

## Reports and failure evidence

Every run generates:

- `target/cucumber-report.html`
- `target/cucumber.json`
- `target/allure-results/`
- `target/surefire-reports/`

Install the Allure CLI and open the interactive report:

```bash
allure serve target/allure-results
```

For failed mobile scenarios, the screenshot and XML page source are attached to both the Cucumber event stream and Allure results.

## Design

- Feature files describe behavior and hold example data.
- Step definitions orchestrate actions and assertions.
- `PostalCodeClient` owns HTTP communication.
- Screen objects own Appium locators and UI interactions.
- `DriverManager` owns a thread-local driver lifecycle.
- Hooks apply only to `@mobile`, so API tests never require Appium.
- Reading-list names include a timestamp to make repeated runs independent.
- There are no fixed sleeps; all synchronization uses explicit waits.

## Test data and stability

The API examples deliberately cover several countries and postal-code formats. A five-second response-time threshold is generous enough to identify a severe regression without turning normal public-network variation into noise.

The mobile scenario uses the official English Wikipedia article title, creates isolated data, and removes the article. UI locators prefer resource IDs and accessibility IDs. Because the Wikipedia application is independently released, locator changes in a newer app build should be reviewed with Appium Inspector and updated only in `WikipediaScreen`.

## Assumptions and limitations

- Android is the executable mobile target for the core submission. The driver and screen separation keeps an iOS implementation straightforward, but an untested iOS claim is intentionally not made.
- The Wikipedia app is in English and starts from a clean state (`noReset=false`). Onboarding is dismissed when present.
- The public API may occasionally be unavailable. Such failures are reported rather than silently retried, because retries could hide service regressions.
- The public app may alter the save flow between releases. The tested application version should be recorded in the assessment notes/commit used for submission.
- Mobile tests should run serially on one device. API scenarios can run in parallel through the provided profile.

## Troubleshooting

- `Could not find a connected Android device`: verify `adb devices` and `DEVICE_UDID`.
- `NoSuchDriverError`: run `appium driver install uiautomator2`.
- App is not found: install `org.wikipedia` or set an absolute `APP_PATH`.
- Element not found after an app update: inspect the current element with Appium Inspector and update the single locator in `WikipediaScreen`.
- Port error: confirm Appium is listening on the URL supplied through `APPIUM_URL`.

## CI

`.github/workflows/api-tests.yml` executes the API suite on pushes and pull requests, and uploads reports even after a failure. Mobile CI is excluded because it needs a hardware/emulator runner; the local command above is deterministic and documented.
