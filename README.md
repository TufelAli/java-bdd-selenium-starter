# Java BDD + Selenium Starter

Minimal Maven project demonstrating a Cucumber feature, step definitions, Page Object Model, explicit wait, and browser cleanup.

## Prerequisites
- JDK 17+
- Maven 3.9+
- Google Chrome installed

Recent Selenium releases can manage compatible drivers through Selenium Manager.

## Run
```bash
mvn test
```

The scenario targets the public SauceDemo training site. The example uses a short implicit wait plus an explicit wait for the page transition; for a production framework, prefer a consistent explicit-wait strategy and avoid mixing wait types. Add environment configuration, screenshots on failure, tags, hooks, and reporting as next steps.
