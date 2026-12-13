<<<<<<< HEAD
# Hoggar: from the models to running code (TD 7, Additional, three sessions)

Java 17 or later, JUnit 5. One folder per session; each one is a complete Maven project.

| Folder | Session | You start from | You add |
|---|---|---|---|
| `session1/` | 1. Specification and UML to code | stubs (`UnsupportedOperationException("TODO")`) and given tests | the classes, then your tests in `Part5MineTest` |
| `session2/` | 2. Principles in code | the reference code of session 1 | change requests CR-1 to CR-4, with your tests |
| `session3/` | 3. Patterns in code | the reference code of session 2, the Tassili library | change requests CR-5 to CR-7 (CR-8 optional), with your tests |

If your own code of the previous session is complete and green, you may continue with it
instead of the session folder: copy the new given files (listed on the sheet) into your project.

## Run the tests

- With Maven: `cd session2` then `mvn test` (one class: `mvn test -Dtest=Cr1UsageReportTest`).
- Without Maven: open the session folder in IntelliJ IDEA or VS Code (Java extension pack); the IDE
  reads `pom.xml` and runs the tests from the green arrows. Maven downloads JUnit the first
  time: do it once at home, with internet.

## Rules

- **Given, do not change**: the package `tassili.client` (a vendor library) and the existing
  helpers in `TestWorld` (you may add your own).
- **Tests of the previous sessions**: change one only when a change request changes the rule or
  the signature it uses (CR-2 and CR-4 do), and keep what it checks. Say which test and why in
  `decisions.md`.
- **Yours**: the code, the tests of each change request (one test per acceptance criterion at
  least), and `decisions.md`.

## Git

One commit per exercise at least, with a message that names it, for example
`CR-2: quota limits per project kind as data (QuotaTable)`. Do not commit `target/`, `.idea/`
or `*.iml` (see `.gitignore`).
=======
# Hoggar-case-study
>>>>>>> 907c2b11759e7d64c7fad8383e992efc1a528e0c
