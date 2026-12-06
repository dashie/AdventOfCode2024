# AdventOfCode

A collection of Java solutions to Advent of Code puzzles, organized by year and supported by shared utilities and tests.

## Repository contents

Solutions are organized by year under `src/main/java/adventofcode`.
Each day is implemented in a `ProblemNN` Java class.
Puzzle input files and available samples are stored under `src/main/resources`.
Tests live under `src/test/java` and check solutions against expected answers.

The repository currently includes these years and days:
- **2015:** days 22 and 23.
- **2023:** days 4 through 23.
- **2024:** days 1 through 25; this is the only year with all 25 days present.
- **2025:** days 1 through 12.
- **2026:** days 1 through 6.

The 2024 set contains an implementation for all 25 daily puzzles.
The other years contain partial selections of daily solutions.
Some days have additional implementations, named with suffixes such as `v2` or `v3`.
These variants allow alternative approaches to the same puzzle to coexist.

Shared code is collected in `src/main/java/adventofcode/commons`.
It includes helpers for parsing puzzle input and working with grids, points, and math.
The common `AoCProblem` class provides the input-loading and solution-running structure.
Solutions can load either puzzle input or sample data through this shared base class.
A starter puzzle class is available in `src/main/java/adventofcode/templates/y0000`.

The project uses Maven and its tests can be run with `mvn test`.


## Utils

Download your puzzle data with `curl "https://adventofcode.com/2024/day/{day}/input"` and your personal session cookie.

Example:

```bash
curl -s "https://adventofcode.com/2024/day/25/input" \
  --cookie session=$(cat misc/keys/session) \
  > src/main/resources/adventofcode/y2024/Problem25.txt
```

And get the full puzzle article text with `curl "https://adventofcode.com/2024/day/{day}"`

Example:

```bash
And get the puzzle text with `curl "https://adventofcode.com/2024/day/1" | htmlq -t article`
```
