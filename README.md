# CE320 Lecture 08 – Live Demo: Build, Break, CI, Revert, Tag

The BankAccount class from Lab 2 as a Gradle project with JUnit 5 tests
and a GitHub Actions CI pipeline.

    ./gradlew build      # compile + run all tests (Windows: gradlew.bat build)

---

## Before the lecture (once)

1. **Create a public GitHub repo**, e.g. `ce320-ci-demo`.
2. In this folder:

       git init -b main
       git add .
       git commit -m "Initial BankAccount project with tests and CI"
       git remote add origin https://github.com/<you>/ce320-ci-demo.git
       git push -u origin main

3. Open the repo's **Actions** tab and check the first run is **green**.
4. **Fallback** (in case the network is slow in the room): do steps 2–3 of the
   demo below once in advance, so a red run and a green run already exist in
   the Actions history. Then reset to the clean state for the live run.
5. Run `./gradlew build` once locally, so dependencies are downloaded before class.

---

## The demo (about 10–12 minutes)

### 1. Clean checkout → one command (2 min)

    git clone https://github.com/<you>/ce320-ci-demo.git
    cd ce320-ci-demo
    ./gradlew build

Say: *"A new teammate is productive in minutes: clone, one command, every test runs."*
Show `build/reports/tests/test/index.html` – the test report.

### 2. Break it on purpose (3 min)

In `src/main/java/BankAccount.java`, method `addInterestUpTo`, change

    interestEarned += days * interestRate * balance;

to

    interestEarned += days * interestRate * (balance + 1);   // "small tweak"

Run `./gradlew build` → **red**: `depositUpdatesBalanceInterestAndDay` and others fail.

Say: *"A one-line change that 'looks harmless' – the tests catch it in seconds (No Bugs)."*

### 3. CI catches it for everyone (4 min)

Pretend someone pushed it without running the tests:

    git commit -am "[Driver: abc123] [Navigator: def456] Tweak interest"
    git push

Open **Actions** → the run turns **red**; click into it and show the failing test in the log.

Say: *"Main is broken for the whole team – stop the line."*

Fix by undoing the change (history is kept, nothing is rewritten):

    git revert HEAD --no-edit
    git push

The next run turns **green**.

### 4. Tag what you release (1 min)

    git tag -a iteration1-demo -m "Version shown at the Iteration 1 demo"
    git push origin iteration1-demo

Say: *"Months later we can rebuild exactly this version."*

---

## Talking points to link back to the slides
- One documented command, same result on every machine (ten-minute build).
- CI runs on a **clean** machine – no "works on my machine".
- When main breaks: stop the line, fix or `git revert`, add the missing test.
- `build/` is generated – it is in `.gitignore`, never committed.
- CE320 project repos are on Tuleap: the same habits apply; CI is shown here on GitHub.
