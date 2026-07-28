# NeetCode 150 — Visual Study Kit

All 150 NeetCode problems, each with **two paired artifacts**:

- **A visual explainer** (`docs/dayN/<slug>.html`) — problem statement, worked examples, edge cases, the key insight, a brute-force contrast, complexity, and an **interactive step-by-step walkthrough** you click through one move at a time.
- **A Java solution + test** (`src/dayN/<Name>.java` and `<Name>Test.java`) — commented to explain *why*, not just *what*, with a runnable test you can use to check your own attempt.

Split into **10 days of 15 problems**, following NeetCode's own category order.

| | |
|---|---|
| Problems | 150 (28 Easy · 101 Medium · 21 Hard) |
| Categories | 18 |
| Tests | 150, all passing |
| Dependencies | None — plain JDK, no Maven/Gradle, no npm |

---

## Quick start

```bash
# Compile everything (from the repo root)
javac -d out $(find src -name '*.java')

# Run all 150 tests
java -cp out AllTests            # → ALL TESTS PASSED

# Run one problem's test
java -cp out day1.TwoSumTest
```

Open an explainer by double-clicking it, or:

```bash
open docs/day1/index.html        # a day's index of all 15 problems
open docs/day1/two-sum.html      # a single problem
```

The HTML is fully self-contained — no server, no build step. It works offline and adapts to light/dark mode.

---

## How to actually use this in 10 days

The material is arranged so you **attempt first and read second**. Reading solutions feels productive and teaches very little; the visual walkthrough exists to be a *hint ladder*, not a first stop.

### The per-problem loop (~20 min)

1. **Read only the top of the page** — the 📋 Problem and 🎯 Examples sections. Stop there. Scroll no further.
2. **Attempt it in code**, in your own scratch file. Give it a real try — 10 minutes for an Easy, 15 for a Medium.
3. **Stuck? Take one hint, not all of them.** In this order:
   - ⚠️ **Edge Cases** — often the nudge you need, without giving the approach away.
   - 💡 **Key Insight** — the "aha" you'd need to invent the solution. Read this and try again *before* going further.
   - 👁 **Visual Walkthrough** — step through the algorithm running on the real example. Watching the state change is usually the moment it clicks.
4. **Then read** ⚡ Approach and 📊 Complexity, and compare against `src/dayN/`.
5. **Verify your own version** against the provided test:
   ```bash
   javac -d out $(find src -name '*.java') && java -cp out day1.TwoSumTest
   ```
6. **Write one line** in your own notes: what was the reusable idea? Not the code — the idea ("sorted input ⇒ two pointers replace a hash map").

### Timeboxing a day (~4–5 hours)

15 problems in a day is a lot. Suggested shape:

| Block | Time | What |
|---|---|---|
| Warm-up | 20 min | Re-solve 2 problems from **2 days ago**, from memory, no page open |
| Main | 3–4 h | New problems, ~20 min each, in canonical order |
| Review | 20 min | Skim today's 💡 Key Insight sections back-to-back — this is the highest-value 20 minutes of the day |

**Do not skip the warm-up.** Solving something once teaches you far less than re-solving it after two days. The warm-up *is* the spaced repetition.

### If you have fewer hours per day

Do a **half-day pace** (~8 problems) and take 19 days instead. Better to finish 150 problems once, properly, than 75 twice while skipping the hard ones. If you must cut, drop Medium problems from over-represented categories — not the Hard ones, which are where the ideas live.

---

## The 10-day plan

| Day | # | Categories | Mix | Hard problems |
|---|---|---|---|---|
| [1](docs/day1/index.html) | 1–15 | Arrays & Hashing · Two Pointers · Sliding Window | 5E 9M 1H | Trapping Rain Water |
| [2](docs/day2/index.html) | 16–30 | Sliding Window · Stack · Binary Search | 2E 10M 3H | Minimum Window Substring · Sliding Window Maximum · Largest Rectangle in Histogram |
| [3](docs/day3/index.html) | 31–45 | Binary Search · Linked List | 3E 9M 3H | Median of Two Sorted Arrays · Merge K Sorted Lists · Reverse Nodes in K Group |
| [4](docs/day4/index.html) | 46–60 | Trees (all 15) | 6E 7M 2H | Binary Tree Maximum Path Sum · Serialize and Deserialize Binary Tree |
| [5](docs/day5/index.html) | 61–75 | Tries · Heap / Priority Queue · Backtracking | 2E 11M 2H | Word Search II · Find Median from Data Stream |
| [6](docs/day6/index.html) | 76–90 | Backtracking · Graphs | 0E 14M 1H | N-Queens |
| [7](docs/day7/index.html) | 91–105 | Graphs · Advanced Graphs · 1-D DP | 2E 9M 4H | Word Ladder · Reconstruct Itinerary · Swim in Rising Water · Alien Dictionary |
| [8](docs/day8/index.html) | 106–120 | 1-D DP · 2-D DP | 0E 12M 3H | Longest Increasing Path in a Matrix · Distinct Subsequences · Burst Balloons |
| [9](docs/day9/index.html) | 121–135 | 2-D DP · Greedy · Intervals | 1E 12M 2H | Regular Expression Matching · Minimum Interval to Include Each Query |
| [10](docs/day10/index.html) | 136–150 | Math & Geometry · Bit Manipulation | 7E 8M 0H | — |

**Days 6–9 are the hard middle.** They have almost no Easy problems and carry 10 of the 21 Hards. If your schedule is going to slip, plan for it to slip there — and consider giving Day 8 (DP) two days, since DP is the category where a shaky foundation hurts most later.

**Day 10 is deliberately the lightest** (7 Easy, no Hard). It makes a good final-day confidence pass — or move it earlier if you want an easier start.

> Day boundaries are batches of 15, **not** category-aligned: Sliding Window straddles Days 1–2, Binary Search straddles Days 2–3, and so on. The day indexes show this honestly with problem-number ranges per category.

---

## Recommended revisit schedule

Days are for learning; revisits are for retention. Add these to the warm-up block:

| On day | Re-solve from memory |
|---|---|
| 3 | Day 1 |
| 4 | Day 2 |
| 5 | Day 3 |
| 6 | Day 1 (again) + Day 4 |
| 7 | Day 5 |
| 8 | Day 2 (again) + Day 6 |
| 9 | Day 7 |
| 10 | Day 8 + every Hard you failed the first time |

Pick **2–3 problems per revisit**, favouring the ones you needed a hint for. Track those — the pages you opened the 👁 walkthrough on are exactly the ones to repeat.

---

## Repo layout

```
src/
  dayN/                    15 solutions + 15 tests per day
  structures/              shared ListNode, TreeNode (with test helpers)
  testutil/Assert.java     hand-rolled assertions (no JUnit)
  AllTests.java            runs all 150 tests
docs/
  assets/shell.css         shared styling
  assets/shell.js          shared step-through engine + renderers
  dayN/index.html          per-day index of 15 problems
  dayN/<slug>.html         one page per problem
PROGRESS.md                canonical 1–150 tracker (problem ↔ file mapping)
```

Every page is a thin wrapper around a `window.PROBLEM` data object; all layout, styling, and interaction lives in the two shared `assets/` files. The step-through supports arrays, grids, hash maps, bar charts, linked lists, binary trees, and directed/undirected graphs.

---

## Things worth knowing

- **Tests assert this repo's exact output, which sometimes differs from LeetCode's sample.** Where a problem accepts any ordering, the test matches what the code here actually returns — e.g. `TopKFrequent` returns `[2, 1]` (draining a min-heap yields least-frequent first) and `TwoSum` returns `{currentIndex, earlierIndex}`. Both are noted on their pages. If you compare your own solution and the test fails on ordering alone, check whether the problem permits any order.
- **Walkthrough traces were verified by execution, not by hand.** Where a trace was non-obvious, the algorithm was instrumented and run, and the printed output transcribed. Several pages also document a *buggy variant* with its real wrong output — and, where relevant, note that the bug is invisible on the obvious test input. Those notes are the most useful thing on the page for avoiding real mistakes.
- **`Assert` deliberately avoids Java's `assert` keyword**, which is a silent no-op without the `-ea` JVM flag. It throws `AssertionError` explicitly instead, so tests can never pass vacuously.
- **Solutions favour clarity over cleverness** where the two conflict, and comments explain the reasoning a reader can't recover from the code — invariants, why a loop runs backwards, why a snapshot is taken before an overwrite.
- **This is a learning kit, not a library.** Nothing here is optimised for reuse in production code.
