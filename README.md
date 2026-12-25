# API Automation — REST Assured + Java + TestNG

REST API automation against the DummyJSON public API using REST Assured, Java 17, TestNG and Maven. Request-spec builder, status/body/header assertions, JSON path validation, positive + negative cases.

By [Syed Irfan](https://github.com/syedirfan-sdet) — Senior QA Automation Engineer / SDET.

## Coverage
- GET /products — 200, list not empty, fields present
- GET /products/{id} — 200, id/title/price match schema expectations
- GET /products/search?q=phone — results contain query term
- GET /products/99999 — 404 negative case
- POST /auth/login — valid demo user returns access token
- POST /auth/login — invalid password rejected (400)

## Structure
```
src/test/java/com/syedirfan/
  base/BaseApiTest.java     request spec + logging
  tests/ProductApiTest.java
  tests/AuthApiTest.java
  utils/ConfigReader.java
src/test/resources/config.properties
testng.xml
TEST_PLAN.md
```

## Run
Prerequisites: JDK 17+, Maven 3.9+, internet access to dummyjson.com.
```bash
mvn test
mvn test -Dbase.url=https://dummyjson.com
```
