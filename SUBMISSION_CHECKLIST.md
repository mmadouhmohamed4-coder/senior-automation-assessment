# Submission Checklist

- [ ] Replace the repository owner/name and add a short personal project description on GitHub.
- [ ] Confirm `mvn clean test -Papi` passes twice.
- [ ] Record the Android OS, emulator/device model, Wikipedia app version, Appium version, and UiAutomator2 version below.
- [ ] Confirm `mvn clean test -Pmobile` passes twice from a clean app state.
- [ ] Open `target/cucumber-report.html` and verify the report is readable.
- [ ] Run `allure serve target/allure-results` and verify attachments on a deliberately failed local run, then revert that deliberate failure.
- [ ] Confirm `git status` does not include APKs, IDE files, reports, credentials, or `.env`.
- [ ] Push the final commit and confirm the GitHub Actions API job is green.
- [ ] Add the repository URL to the submission email.

## Execution record

| Item | Value |
| --- | --- |
| Test date | |
| Git commit SHA | |
| Java / Maven | |
| Android version | |
| Device / emulator | |
| Wikipedia version | |
| Appium / UiAutomator2 | |
| API result | |
| Mobile result | |
