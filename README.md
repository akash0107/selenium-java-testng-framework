# Selenium Java + TestNG Framework

[![UI tests](https://github.com/akash0107/selenium-java-testng-framework/actions/workflows/ui-tests.yml/badge.svg)](https://github.com/akash0107/selenium-java-testng-framework/actions/workflows/ui-tests.yml)
![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4-43B02A?logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7-FF7F00)
![Allure](https://img.shields.io/badge/report-Allure-6E3FF3)

A Selenium 4 UI framework in Java, tested against [The Internet](https://the-internet.herokuapp.com), a site built to collect the pages that make browser automation hard: late-loading content, async controls, JavaScript dialogs, new windows, nested frames, shadow DOM, HTML5 drag and drop and sortable tables.

The point of the repo is how it handles those cases: explicit waits on real conditions, no sleeps, no implicit waits, no retries.

## What this repo shows

| Area | How it's done |
| --- | --- |
| **Page Object Model** | One class per page with intent-level methods (`loginAs`, `startAndWaitForResult`); locators never leak into tests |
| **Synchronisation** | Explicit `WebDriverWait` on the state each step needs (visibility, staleness, clickability, window count, frame availability) |
| **Parallel runs** | A `ThreadLocal` driver per test method; TestNG runs 4 methods at once |
| **Cross-browser** | Chrome, Firefox and Edge from one switch, `-Dbrowser=`, with drivers resolved by Selenium Manager |
| **Remote execution** | `-Dgrid.url=` runs the same suite on a Selenium Grid; `docker-compose.yml` starts one locally |
| **Failure evidence** | A TestNG listener attaches a screenshot, the URL and the page source to Allure, and saves the screenshot for CI |
| **Data-driven** | Rejected logins and special keys run from TestNG data providers |
| **Hard cases** | HTML5 drag and drop, shadow roots with Selenium 4's `getShadowRoot()`, nested framesets, alerts, multiple windows |
| **CI** | GitHub Actions: Chrome and Firefox in parallel against a copy of the site built from source in a container, plus a nightly run against the public site |

## Coverage

26 tests, 4 of them tagged `smoke`.

| Class | Tests | Covers |
| --- | :-: | --- |
| `AuthenticationTest` | 5 | Valid login, 3 rejected logins (data provider), logout ends the session |
| `DynamicContentTest` | 4 | Hidden element revealed, element rendered late, checkbox removed and restored, input enabled |
| `BrowserFeaturesTest` | 6 | Alert, confirm, prompt, new window, nested frames, shadow DOM |
| `InputsAndFormsTest` | 7 | Checkboxes, dropdown, 4 special keys (data provider), file upload |
| `MouseAndTablesTest` | 4 | Hover captions, HTML5 drag and drop, numeric sort by amount, descending sort by name |

## Architecture

```mermaid
flowchart LR
  T[TestNG tests] --> P[Page objects]
  P --> B[BasePage<br/>explicit waits]
  B --> DM[DriverManager<br/>ThreadLocal]
  DM --> DF[DriverFactory]
  DF -->|local| L[Chrome · Firefox · Edge]
  DF -->|grid.url| G[Selenium Grid]
  C[Config<br/>properties + -D overrides] --> DF
  T -.on failure.-> E[Evidence listener<br/>screenshot · source · URL]
```

```
src
├── main/java/com/akashdebnath/ui
│   ├── config/        Config (properties with -D overrides), Browser enum
│   ├── driver/        DriverFactory (local or grid), DriverManager (ThreadLocal)
│   └── pages/         BasePage + one page object per screen
└── test
    ├── java/.../tests       BaseTest + feature-grouped test classes
    ├── java/.../listeners   FailureEvidenceListener
    └── resources/files      Upload fixture
testng.xml / testng-smoke.xml   Full and smoke suites
docker-compose.yml              Local Selenium containers
```

## Design decisions

- **No implicit waits, ever.** Mixing implicit and explicit waits makes timeouts unpredictable. Every wait in this repo names the condition it's waiting for, so a failure says what never happened.
- **Wait for the right thing.** Removing the checkbox waits for the old element to go *stale*, not just invisible, which proves the DOM really changed. Dynamic loading waits for the spinner to disappear before reading the result.
- **HTML5 drag and drop is fired as real DragEvents.** WebDriver's `Actions.dragAndDrop` doesn't trigger the HTML5 drag API in Chromium. The page object dispatches the same events the browser would, so the page's own handlers do the swap and the test still checks behaviour.
- **Read tables by header name.** Columns are found by their header text, so reordering columns doesn't break the sort tests, and amounts are compared as numbers, which catches the classic "sorted as text" bug.
- **No retry analyzer.** Retries hide flaky tests instead of fixing them. These tests were run repeatedly in parallel to make sure they're stable without one.
- **A fresh browser per test.** It costs a second per test and buys complete isolation, which is what makes parallel runs safe.

## Run it

Requires Java 21, Maven, and Chrome or Firefox.

```bash
mvn test                                        # all tests, headless Chrome, public site
mvn test -DsuiteXmlFile=testng-smoke.xml        # smoke only
mvn test -Dbrowser=firefox -Dheadless=false     # watch it in Firefox
mvn allure:serve                                # open the Allure report
```

Against a local copy of the site:

```bash
git clone https://github.com/saucelabs/the-internet && cd the-internet
docker build -t the-internet . && docker run -d -p 9292:5000 the-internet
mvn test -Dbase.url=http://localhost:9292       # from this repo
```

On a Selenium Grid in Docker:

```bash
docker compose up -d
mvn test -Dgrid.url=http://localhost:4444 -Dbrowser=chrome
```

Every key in `src/main/resources/config.properties` can be overridden with `-D`.

---

Built by [Akash Debnath](https://akashdebnath.in), Senior SDET.
