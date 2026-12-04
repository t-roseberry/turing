import sys


def load_rules(filename):
    """Return rules keyed by (state, read), with (write, move, next) values."""
    rules = {}
    with open(filename, encoding="utf-8") as file:
        for line in file:
            line = line.strip()
            if not line or line.startswith("#"):
                continue
            state, read, write, move, next_state = line.split()
            rules[(state, read)] = (write, move, next_state)
    return rules


def main():
    if "-h" in sys.argv[1:] or "--help" in sys.argv[1:]:
        print("Usage: python turing.py <rule-file> <input-tape>")
        return 0
    if len(sys.argv) != 3:
        print("Usage: python turing.py <rule-file> <input-tape>", file=sys.stderr)
        return 1

    rules = load_rules(sys.argv[1])
    input_tape = sys.argv[2]

    # TODO: Build the simulator using rules and input_tape.
    print("Simulator not implemented yet.", file=sys.stderr)
    return 1


if __name__ == "__main__":
    sys.exit(main())
