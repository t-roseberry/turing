# Turing machine project

Choose either Python or Java and use that language for the whole project. Follow
the assignment for the full requirements, tests, time limits, and working rules.
The loader examples in the assignment may contain formatting errors; use the
files in this repository instead.

The starter code reads a rule file and accepts an input tape. It does **not**
simulate a Turing machine yet. Run the commands below from this directory.

## Python

Requires Python 3. Run, for example:

```text
python turing.py flip.txt 1011
```

In `turing.py`, `load_rules(filename)` returns a dictionary. A key is
`(state, read)` and its value is `(write, move, next_state)`. For example,
the rule `start 1 0 R start` becomes
`rules[("start", "1")] = ("0", "R", "start")`.
The command-line values are in `sys.argv`: the filename is at index 1 and
the input tape is at index 2. You do not need to change the loader.

## Java

Requires a JDK (Java 8 or newer). Compile and run, for example:

```text
javac Rules.java Turing.java
java Turing flip.txt 1011
```

From Command Prompt, you can also run `run.bat flip.txt 1011`. It compiles the
Java sources and then passes the rule file and input tape to the simulator.

In `Rules.java`, `Rules.load(filename)` returns an `ArrayList<String[]>`. Each
array contains five strings in this order: state, read, write, move, next
state. The entry point is in `Turing.java`: the filename is `args[0]` and
the input tape is `args[1]`. You do not need to change the loader.

## Your work

The Python command reports that the simulator is not implemented. The Java
command prints the loaded rule table, the input tape with the head position in
brackets, and the first rule as starter output. Neither version simulates a
Turing machine yet. Replace the TODO and starter output in your chosen
language with your own simulator. It must:

- Start in state `start`, with the head on the leftmost input symbol.
- Find the rule for the current state and scanned symbol; write, move, and
  change state in that order. The tape must grow in both directions, with
  unwritten cells blank (`_`).
- Stop in state `halt`, stop as `STUCK` if no rule matches, or stop as `LIMIT`
  at 10,000 steps. Report the status, step count, and final tape with leading
  and trailing blanks trimmed.
- Choose and document a consistent behavior for empty input, or ask your
  teacher. The supplied tests all use nonempty input.

Test with `flip.txt`, `inc.txt`, `add.txt`, `parity.txt`, and `loop.txt` using
the inputs and expected results in the assignment. Then design and test your
own rule table for Part 2. Commit your work often.
