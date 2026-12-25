# Test Plan — DummyJSON API Automation

## 1. Objective
Validate DummyJSON products and auth APIs with automated API functional automation (REST Assured + TestNG): status, body, headers, JSON path, negative cases tests, catching regressions early and giving fast, repeatable feedback on every change.

## 2. Scope
**In scope:** GET products list/detail/search, 404 negative, POST auth login valid/invalid, response schema fields, headers/content-type
**Out of scope:** production data, payment transactions with real money, performance/load testing, security penetration testing, third-party integrations beyond the demo app.

## 3. Test approach
- Page Object / screen-object pattern; tests contain assertions only, locators live in page classes.
- Data-driven where useful; independent tests (no order dependency); setup/teardown via base class/hooks.
- Smoke suite for every commit, full regression nightly / before release.
- Screenshots/logs captured on failure; HTML reports archived per run.

## 4. Test types
API functional automation (REST Assured + TestNG): status, body, headers, JSON path, negative cases: functional positive/negative, boundary, usability of error messages, regression.

## 5. Environment
DummyJSON public API (https://dummyjson.com), JDK 17, Maven; no auth key required for demo endpoints
- Java 17, Maven 3.9+, Git. Test data: public demo accounts only, no real customer data.

## 6. Entry / exit criteria
**Entry:** API reachable, demo credentials emilys/emilyspass valid
**Exit:** All API tests pass, response-time assertions within threshold, no contract-breaking field changes

## 7. Defect management
Log defects with steps, expected vs actual, screenshot/log, severity (Blocker/Critical/Major/Minor). Retest fix + regression around the fix before closure. No open Blocker/Critical at release.

## 8. Risks & mitigation
- Public API data changes: assert structure/types, not exact catalogue values.
- Rate limits/downtime: log request/response on failure, retry smoke once.
- Token expiry: login per suite, never hardcode tokens.

## 9. Deliverables
Automated suite in this repo, test execution report, defect log, this test plan.

## 10. Schedule (sample)
Day 1: setup + smoke. Day 2-3: functional coverage. Day 4: negative/boundary + stabilise flaky tests. Day 5: regression run + report.
