# Flaky Test Demo
Sleep-based vs explicit-wait login test, 20 runs each.
Result: sleep-based 16/20 passed (20% flake), explicit wait 20/20.
Run: mvn test

## Structure
- base/ BaseTest setup/teardown
- pages/ Page Objects (LoginPage: sleep vs explicit wait)
- tests/ TestNG tests
- utils/ ConfigReader, WaitUtils
- config/ config.properties
- reports/ TestNG report
