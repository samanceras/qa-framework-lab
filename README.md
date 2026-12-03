# QA Framework Lab

![Tests](https://github.com/samanceras/qa-framework-lab/actions/workflows/tests.yml/badge.svg)

UI and API test automation framework built with **Java 21, Selenium 4, TestNG, REST Assured and
Allure**. Created by Sergio Mancera, QA Automation Engineer, as a technical lab and portfolio project.

## What it shows

- **Page Object Model** with an abstract `BasePage` and one class per page.
- **Thread-safe WebDriver** (`ThreadLocal`) so tests can run in parallel.
- **Configurable execution**: browser, headless mode and URLs from `config.properties`, overridable with `-D` flags.
- **Explicit waits only** (`WaitUtils`), no `Thread.sleep` or implicit waits.
- **Data-driven tests** with TestNG `@DataProvider`.
- Common UI challenges: login, dropdowns, dynamic loading, JavaScript alerts, multiple windows.
- **API tests with REST Assured** (Restful Booker): token auth, create, read, delete and negative cases.
- **Allure reports** with steps, API request/response logs and screenshots on failure.
- **CI with GitHub Actions** on Chrome and Firefox, publishing the Allure report as an artifact.

## Project structure

```
src/main/java/com/framework/lab/
  api/        REST Assured API client
  base/       BasePage, DriverFactory
  config/     ConfigReader
  pages/      Page objects
  utils/      WaitUtils
src/test/java/com/framework/lab/
  api/        API tests
  base/       BaseTest
  listeners/  Screenshot on failure
  tests/      UI tests
```

## Running tests

```bash
mvn test                                     # full suite (UI + API), Chrome
mvn test -Dbrowser=firefox -Dheadless=true   # another browser, headless
mvn test -DsuiteXmlFile=testng-api.xml       # API tests only
mvn test -Dgroups=smoke                      # smoke tests only
mvn allure:serve                             # open the Allure report
```

Requirements: Java 21, Maven 3.9+ and Chrome or Firefox installed (Selenium Manager downloads the driver).

## Applications under test

- UI: [The Internet](https://the-internet.herokuapp.com)
- API: [Restful Booker](https://restful-booker.herokuapp.com)
