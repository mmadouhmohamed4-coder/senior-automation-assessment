# Test Strategy

## Objective

Provide fast confidence in the postal-code endpoint and prove the critical Wikipedia reading-list journey through observable behavior.

## API risks and coverage

| Risk | Coverage |
| --- | --- |
| Valid input returns wrong location | Exact country/post-code assertions and complete place checks |
| Only one postal format works | Examples from the US, Germany, and Canada |
| Invalid values are accepted | Unknown country, postal code, and malformed value examples |
| Broken or incomplete contract | Required place keys and non-empty values |
| Invalid coordinates | Latitude and longitude boundary checks |
| Major performance regression | Generous five-second response-time check |
| Non-deterministic GET | Repeated request compared on domain data |

The suite avoids asserting response headers the service does not contractually guarantee. Negative response bodies are also not over-specified because the endpoint currently expresses absence primarily through HTTP status.

## Mobile risks and coverage

| Risk | Coverage |
| --- | --- |
| Relevant article cannot be found/opened | Search and matching-result navigation |
| Save action does not persist | Open list and assert one matching article |
| Duplicate save creates duplicate content | Repeat save action and assert count remains one |
| Remove action only appears successful | Wait for and assert zero matching articles |
| Test data collides between runs | Timestamp-based list name and cleanup |
| Failure cannot be diagnosed | Screenshot and page source attachments |

## Out of scope

- API load, penetration, localization, and accessibility testing.
- Wikipedia authentication, syncing, offline reading, and multi-device behavior.
- iOS execution, because the core task can be demonstrated completely and honestly on Android. Platform-specific screens can be added behind the existing driver boundary.

## Exit criteria

- All `@api` scenarios pass twice consecutively.
- The `@mobile` scenario passes twice on the documented device/app build.
- HTML and Allure result files are generated.
- A clean clone can be configured using only the README.
