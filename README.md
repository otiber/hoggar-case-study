# Hoggar case study: from UML models to running, well-designed Java code

This repository contains the starting code for **TD 7 (Additional)** of the Software
Engineering course at ENSIA. You will build the booking core of *Hoggar*, the school's GPU
cluster, in three 90-minute sessions:

| Session | Topic | You start from | You deliver |
|---|---|---|---|
| **7.1** | From the specification and the UML models to Java | skeleton classes and given tests | the classes, your own tests, `decisions.md` |
| **7.2** | Design principles (SOLID) in the code | the reference code of 7.1 | change requests CR-1 to CR-4, with your tests |
| **7.3** | Design patterns in the code | the reference code of 7.2 | change requests CR-5 to CR-7 (CR-8 optional), with your tests |

The **worksheet** of each session (a PDF from your instructor) holds the specification,
the UML models, the change requests and the questions. This README tells you how to set up,
run and organise your work. Read the worksheet first.

> **Each session folder contains the reference solution of the previous session.** Finish
> your own work on a session before you open the next folder: reading the solution first
> removes most of what the exercise teaches.

---

## Contents

1. [What you need](#1-what-you-need)
2. [Get your own copy](#2-get-your-own-copy)
3. [Repository layout](#3-repository-layout)
4. [Run the tests](#4-run-the-tests)
5. [Session 7.1: from the models to code](#5-session-71-from-the-models-to-code)
6. [Session 7.2: design principles](#6-session-72-design-principles)
7. [Session 7.3: design patterns](#7-session-73-design-patterns)
8. [Rules: what you may change](#8-rules-what-you-may-change)
9. [decisions.md](#9-decisionsmd)
10. [Git: how to commit](#10-git-how-to-commit)
11. [Troubleshooting](#11-troubleshooting)

---

## 1. What you need

| Tool | Version | Check with |
|---|---|---|
| Java Development Kit (JDK) | **17 or later** | `java -version` and `javac -version` |
| Maven *or* an IDE that reads Maven projects | Maven 3.8+; IntelliJ IDEA; VS Code with the *Extension Pack for Java* | `mvn -v` |
| Git | any recent version | `git --version` |

You do **not** need to install Maven if you use IntelliJ IDEA (it bundles Maven) or VS Code
with the Java extensions.

**Do this at home, with internet, before session 7.1:** open `session1` and run the tests
once (see [section 4](#4-run-the-tests)). The first run downloads JUnit 5; the school network
may be slow or filtered.

---

## 2. Get your own copy

Work in **your own private repository**, so that your history shows your work and other
students do not see your solutions. Do not open pull requests against this repository.

```bash
# 1. Clone this repository
git clone https://github.com/otiber/hoggar-case-study.git
cd hoggar-case-study

# 2. Create an EMPTY private repository on GitHub (no README, no licence),
#    then point your copy to it
git remote rename origin upstream
git remote add origin https://github.com/<your-account>/<your-private-repo>.git
git push -u origin main
```

If you work in pairs, one student creates the repository and adds the other as a
collaborator. Both students commit (see [section 10](#10-git-how-to-commit)).

If the instructor updates this repository later (for example, a fix in a given file):

```bash
git pull upstream main
```

---

## 3. Repository layout

```text
hoggar-case-study/
├── README.md          this file
├── decisions.md       your design decisions, all sessions (template)
├── .gitignore         keeps build output and IDE files out of Git
├── session1/          a complete Maven project
├── session2/          a complete Maven project
└── session3/          a complete Maven project
```

Each session folder is a **separate Maven project** with the same structure:

```text
sessionN/
├── pom.xml                      Java 17, JUnit 5
└── src/
    ├── main/java/hoggar/        the domain code (package hoggar)
    │   └── infra/               (7.2, 7.3) stand-ins for Slurm, the mail server...
    └── test/java/hoggar/        the tests
```

Session 7.3 also contains `src/main/java/tassili/client/`, a vendor library you must not
modify.

**Open one session folder at a time** in your IDE (open `session1`, not the repository
root): the three projects have the same Maven coordinates and would clash in one workspace.

---

## 4. Run the tests

### With Maven (command line)

```bash
cd session1
mvn test                                  # all the tests of the session
mvn test -Dtest=Part1QuotaProjectTest     # one test class
mvn test -Dtest=Part3BookTest#noFreeGpusMeansNoCallToTheScheduler   # one test
```

### With IntelliJ IDEA

*File > Open*, choose the `sessionN` folder, accept *Trust project* and let it import Maven.
Then right-click `src/test/java` > *Run 'All Tests'*, or click the green arrow next to a test
class or a test method.

### With VS Code

*File > Open Folder*, choose the `sessionN` folder, wait for the Java extensions to import the
project, then use the *Testing* view (the flask icon) or the *Run Test* links above each test.

### What you should see at the start of each session

| Folder | At the start | Why |
|---|---|---|
| `session1` | **all 233 tests fail**, most with `UnsupportedOperationException: TODO` | the classes are skeletons: that is your job |
| `session2` | **240 tests pass**; the four `Cr*Test` classes contain no test yet | you start from working code and add change requests |
| `session3` | **260 tests pass**; the four `Cr*Test` classes contain no test yet | same |

If what you see is different, check [section 11](#11-troubleshooting) before you change any
code.

---

## 5. Session 7.1: from the models to code

**Goal.** Turn the specification (S1 to S14, rules R-1 to R-7) and the TD 6 models (class
diagram, UC-1 sequence diagram, state machine of a booking) into Java, guided by tests.

**Starting point.** `session1/src/main/java/hoggar/` contains every class with its public
methods; each body throws `UnsupportedOperationException("TODO")`. You decide the fields, the
visibility, the collections and the checks. Some files are complete and given: the interfaces
`Scheduler` and `Mailer`, the enumerations, `BookingResult` and
`IllegalTransitionException`.

**Work order** (one exercise of the worksheet = one group of tests = one commit):

| Exercise | Make these tests pass | Main classes |
|---|---|---|
| C-1 | `Part1QuotaProjectTest` | `Quota`, `User`, `Student`, `Teacher`, `Project` |
| C-2 | `Part2PeriodNodeTest` | `Period`, `Node` |
| C-3 | `Part3BookTest` | `BookingService.book` |
| C-4 | `Part4StatesTest` | the transitions of `Booking` |
| C-5 | `Part5MineTest` (**you write the tests**) | `BookingService.cancel` |
| P-1 (optional) | `OptionalThreadsTest` | `Node` under two threads |

`Part5MineTest` lists, in a comment, the six rules you must test. `TestWorld` provides a
ready-made world (users, a project, a node, dates) and two fakes, `FakeScheduler` and
`FakeMailer`, that record the calls they receive.

**Done when:** all the tests of `session1` pass, including yours; `decisions.md` (section
"Session 1") is filled in; there is at least one commit per exercise.

---

## 6. Session 7.2: design principles

**Goal.** The client sends four change requests. Implement them so that the next change is
cheap, and name the principle each one illustrates (SRP, OCP, ISP, DIP; LSP is practised on
paper).

**Starting point.** `session2` is the reference code of 7.1, plus stand-ins for the real
infrastructure in `hoggar.infra` (`SlurmScheduler`, `SmtpMailer`: they print instead of
calling a server). If your own 7.1 code is complete and green, you may continue with it
instead: copy `infra/` and the four `Cr*Test` files into your project.

**Work order:**

| Change request | Your test class | Topic |
|---|---|---|
| CR-1 | `Cr1UsageReportTest` | the weekly usage report (CSV) |
| CR-2 | `Cr2QuotaByKindTest` | the quota depends on the project kind |
| CR-3 | `Cr3QueriesTest` | a read-only view for the student club's mobile app |
| CR-4 | `Cr4AuditTest` | the central audit log; one place that creates the concrete objects |

Each `Cr*Test` file lists the **acceptance criteria** of its change request in a comment and
contains no test. For each change request:

1. Write **at least one test per acceptance criterion**, and watch it fail.
2. Write the code. You choose the names of the new classes and methods.
3. Run **all** the tests of the folder, not only the new ones.
4. Commit, then fill in the row of the change request in `decisions.md`.

CR-2 and CR-4 change method or constructor signatures, so some tests of 7.1 will stop
compiling. Update them, keep what they check, and say which ones in `decisions.md` (see
[section 8](#8-rules-what-you-may-change)).

---

## 7. Session 7.3: design patterns

**Goal.** Four more change requests. Apply a design pattern where it absorbs a real
variation (Strategy, Adapter, Decorator, Observer), and refuse a pattern where it does not.

**Starting point.** `session3` is the reference code of 7.2, plus what the client gives you:

| Given | What it is |
|---|---|
| `SchedulerUnavailableException` | thrown when a scheduler cannot be reached |
| `Scheduler` (Javadoc) | the written **contract** every scheduler must respect |
| `tassili.client` | the vendor library of the Tassili cluster: **do not modify it** |
| `SandboxTassiliClient` | an in-memory Tassili client for your tests |
| `TestWorld.FlakyScheduler` | a fake scheduler that is unavailable for its first *n* calls |
| `TestWorld.TickingClock` | a clock that moves 5 ms each time it is read |

**Work order:**

| Change request | Your test class | Topic |
|---|---|---|
| CR-5 | `Cr5ChargingTest` | off-peak charging |
| CR-6 | `Cr6AdapterTest` | booking nodes of the Tassili cluster through the vendor library |
| CR-7 | `Cr7DecoratorTest` | retries and a call log around any scheduler |
| CR-8 (optional) | `Cr8ObserverTest` | reactions to booking decisions (e-mail, audit, ...) |

Your tests must run **without network and without waiting**: when a requirement involves
time (pauses of 200 ms, durations in ms), give your classes the clock or the waiting as a
dependency, as `TickingClock` suggests.

`hoggar.app.HoggarApp` (from 7.2) has a `main` method that assembles the application; run it
from your IDE to see the objects working together.

---

## 8. Rules: what you may change

| | Rule |
|---|---|
| **Given, do not change** | the package `tassili.client`; the existing helpers in `TestWorld` (you may add your own helpers) |
| **Tests of a previous session** | change one only when a change request changes the rule or the signature it uses; keep what it checks, and record which test and why in `decisions.md`. Never delete a test or weaken an assertion to make it pass. |
| **Yours** | all the code in `hoggar` and `hoggar.infra`; your tests; `decisions.md` |

The tests fix the **names**; the specification, the models and the change requests fix the
**meaning**; you decide the rest, and write it down.

---

## 9. decisions.md

`decisions.md` is part of what is assessed. It has one section per session. Each entry says:

- **the element**: a UML element (diagram and element) or a change request;
- **what you wrote** in the code;
- **why**: the rule, multiplicity, principle or pattern, *and* what would go wrong otherwise.

A good entry:

> Class diagram, `Project -- Student`, `1..*` · The constructor throws
> `IllegalArgumentException` on an empty list, and `students()` returns `List.copyOf(...)` ·
> Otherwise a caller could add an outsider through the returned list and pass `isMember`
> (R-7) without any check.

A weak entry: *"I used a list because it is easy."*

Also record the places where the specification and the models were **silent** and what you
decided. Each worksheet asks for some.

---

## 10. Git: how to commit

- **One commit per exercise or change request**, at least; more is better.
- The message names the exercise and says what changed:

  ```text
  C-2: Period as an immutable record; Node.hold checks and creates in one step
  CR-2: quota limits per project kind as data (QuotaTable)
  CR-6: TassiliScheduler adapts the vendor client to the Scheduler contract
  ```

- Commit only when **all** the tests of the folder pass, or say in the message what is still
  red and why (`WIP C-3: refusal branch, Part3 test 3 still failing`).
- In pairs, **alternate**: the driver of an exercise makes its commit, so that the history
  shows both students' work.
- Never commit `target/`, `.idea/`, `.vscode/` or `*.iml`: `.gitignore` already excludes them.
  Check with `git status` before `git add .`.

---

## 11. Troubleshooting

| Symptom | Likely cause and fix |
|---|---|
| `mvn: command not found` | Maven is not installed: run the tests from IntelliJ or VS Code instead, or install Maven and add its `bin` folder to `PATH`. |
| `release version 17 not supported` / `invalid target release` | Your JDK is older than 17, or Maven uses another JDK. Check `mvn -v`; set `JAVA_HOME` to a JDK 17+. |
| The IDE shows red imports for `org.junit...` | The Maven import has not finished or failed: reload the Maven project (IntelliJ: *Maven* tool window > *Reload*; VS Code: *Java: Clean Java Language Server Workspace*). |
| `Could not resolve dependencies` / timeouts | No internet access to Maven Central: run once at home, then work offline (`mvn -o test`). |
| "No tests were found" | You opened the repository root instead of a `sessionN` folder, or a test method is not annotated with `@Test`. |
| The session 7.1 tests all fail | Expected at the start: implement the classes (section 5). |
| A CSV test fails only on your computer (`2,5` instead of `2.5`) | Your system language formats decimals with a comma. Read question CR-1 (d) of the worksheet: the fix belongs in your code, not in your settings. |
| `OptionalThreadsTest` fails some rounds | Two threads reach `Node.hold` at the same time. Read worksheet questions C-2 (d) and P-1. |
| Tests of 7.1 no longer compile after CR-2 or CR-4 | Expected: update their calls, keep their assertions, and record it in `decisions.md`. |

If you are still stuck, write down the exact command, the full error message and what you
already tried, then ask your instructor or tutor.
