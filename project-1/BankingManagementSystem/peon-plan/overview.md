# BankingManagementSystem — Maven & JUnit Fix Plan

## 1. Context

The `BankingManagementSystem` Maven project has a misconfigured `pom.xml` that prevents reliable builds and test execution. The user wants to write JUnit 5 tests (e.g., `AccountTest.java`) but encounters vague Eclipse errors. While Eclipse's cached classpath currently allows tests to run, the underlying pom.xml is broken and will fail on any fresh checkout or CI environment.

## 2. Decisions

| Decision | Choice | Rationale |
|---|---|---|
| JUnit version | JUnit Jupiter 5.7.2 / Platform 1.7.2 | Already declared in pom.xml; sufficient for the project's needs. Keep existing versions to minimize churn. |
| Remove `junit-platform-suite-api` | Delete the dependency | Not used anywhere in the project. The `${junit.platform.version}` property it references is undefined, causing Maven resolution failures. |
| Define `${junit.platform.version}` property | Add `<properties>` block | If any future JUnit Platform dependency is needed, versions will be centrally managed. |
| Test directory structure | Create `src/test/java/` and move tests there | Maven convention requires tests in `src/test/java/`. The current layout puts tests alongside production code in `src/`, which is non-standard and breaks Maven lifecycle goals (`mvn test`). |
| Add `maven-surefire-plugin` | Version 3.0.0-M7 | JUnit 5 requires Surefire 2.22.0+. Version 3.x is the modern standard and auto-detects JUnit 5. |
| Add project encoding | `UTF-8` | Standard Maven practice, eliminates the Eclipse warning. |
| Java compiler release | Keep `25` | Confirmed Java 25 JRE is installed (`25.0.4`). |
| Unused source warnings | Leave as-is | These are compiler warnings, not errors. Not part of this fix scope. |

### Rejected alternatives
- **Adding `<properties>` with `${junit.platform.version}=1.7.2` and keeping `junit-platform-suite-api`**: Unnecessary dependency adds complexity with zero benefit.
- **Downgrading Java version**: No need — Java 25 is available and works.
- **Keeping tests in `src/` with custom `testSourceDirectory`**: Non-standard, confusing for any developer or CI. Moving to `src/test/java/` is the correct fix.

## 3. Architecture

```
BankingManagementSystem/
├── pom.xml                          ← FIXED: properties, dependencies, plugins
├── src/
│   └── com/banking/                 ← production code (unchanged)
│       ├── Main.java
│       ├── BankOperations.java
│       ├── exception/
│       │   ├── InsufficientBalanceException.java
│       │   └── InvalidAccountException.java
│       ├── model/
│       │   ├── Account.java
│       │   ├── CurrentAccount.java
│       │   ├── SavingsAccount.java
│       │   ├── Customer.java
│       │   └── Transaction.java
│       └── utility/
│           └── InputUtility.java
└── src/test/java/                   ← CREATED: test source directory
    └── com/banking/model/
        └── AccountTest.java         ← MOVED from src/com/banking/model/
```

## 4. Affected Code

### Changed files:
| File | Action | Details |
|---|---|---|
| `pom.xml` | **Rewrite** | Add `<properties>`, remove `junit-platform-suite-api`, add `maven-surefire-plugin`, add encoding |
| `src/test/java/com/banking/model/AccountTest.java` | **Created** | Moved from `src/com/banking/model/AccountTest.java` |

### Unchanged files:
- All production source files in `src/com/banking/`
- `.project`, `.settings/` (Eclipse config files)

## 5. Rules and Constraints

- **Maven standard layout**: Tests must reside in `src/test/java/`.
- **No advanced Java features**: The project uses Java 8+ fundamentals (Scanner, if-else, basic classes). Keep dependencies minimal.
- **JUnit 5 only**: No JUnit 4 or vintage engine needed.
- **No external test libraries beyond Mockito**: `mockito-core` is already declared and should remain.
- **Encoding**: `UTF-8` for all source files.

## 6. Acceptance Criteria

| # | Criterion | Test / Verification |
|---|---|---|
| AC1 | `mvn clean compile` succeeds with zero errors | Run `mvn clean compile`; exit code 0, no ERROR lines |
| AC2 | `mvn test` runs all test classes with no build errors | Run `mvn test`; tests execute, only expected failures (e.g., `fail("Not yet implemented")`) |
| AC3 | `AccountTest.testNextId()` passes | The `testNextId` method in `AccountTest.java` asserts `Account.nextId` behavior correctly |
| AC4 | No undefined Maven properties in `pom.xml` | No `${...}` references that resolve to empty strings; `mvn help:effective-pom` shows all properties resolved |
| AC5 | No `junit-platform-suite-api` dependency in effective POM | `mvn dependency:tree` does not list `junit-platform-suite-api` |
| AC6 | Test class is in standard Maven location `src/test/java/` | File exists at `src/test/java/com/banking/model/AccountTest.java`; original location `src/com/banking/model/AccountTest.java` no longer exists |

## 7. Test Strategy

- **Existing tests**: `AccountTest.testNextId()` — already written, should pass after the move.
- **Existing test**: `AccountTest.test()` — contains `fail("Not yet implemented")`; expected to fail. This is intentional stub code, not a bug.
- **No new tests to write**: This increment only fixes the build/test infrastructure. The implementation agent should not add test logic.
- **Verification**: Run `mvn test` after changes to confirm the test lifecycle works end-to-end.

## 8. Open Questions

- **none** — all configuration decisions are resolved based on codebase analysis.
