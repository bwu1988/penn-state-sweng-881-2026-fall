# JSON-java tests

These are the tests for our SWENG 881 course project. They test JSON-java (https://github.com/stleary/JSON-java) with input domain modeling, graph based testing, and acceptance tests.

JSON-java is included as a Git submodule pinned to commit 2cd0a8c, so every run uses the same library code.

## Run

```
git clone --recurse-submodules https://github.com/bwu1988/penn-state-sweng-881-2026-fall.git
cd penn-state-sweng-881-2026-fall
docker run --rm -v "$PWD":/w -w /w maven:3.9.9-eclipse-temurin-21 mvn test
```

GitHub Actions runs the same command on every push.

## Layout

- GetIntIspTest and EscapeIspTest use input domain modeling with Base Choice Coverage.
- NextStringGraphTest and EscapeGraphTest use Edge Coverage on the control flow graphs of JSONTokener.nextString and XML.escape. The graphs are in the project report.
- The acceptance tests are Cucumber feature files in src/test/resources/features. RunAcceptanceTest runs them, and their step definitions are in JsonSteps and WeatherSteps.

Three tests fail on purpose because they expose two defects:

- EscapeIspTest t07. XML.unescape cannot read back the numeric reference that XML.escape writes for U+0001. This is upstream issue #1089.
- NextStringGraphTest t09. JSONTokener.nextString accepts a signed number after backslash u, so the text \u-001 becomes U+FFFF instead of an error. The acceptance scenario "Strict mode rejects a unicode escape that is not 4 hexadecimal digits" fails for the same reason.
