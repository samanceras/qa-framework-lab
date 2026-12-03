# Project conventions for AI agents

Java 21 + Selenium 4 + TestNG + REST Assured + Allure. When generating or fixing code:

- Page objects live in `src/main/java/.../pages`, extend `BasePage` and implement `path()`.
- Tests extend `BaseTest` and never create a WebDriver directly; use `DriverFactory`.
- Use `WaitUtils` for synchronisation. Never use `Thread.sleep` or implicit waits.
- Configuration comes from `ConfigReader`; never hard-code URLs.
- API calls go through the clients in `api/`; tests only assert.
- Do not delete or weaken assertions to make a test pass.
- Run `mvn test -Dheadless=true` (or the affected class with `-Dtest=ClassName`) before finishing.
