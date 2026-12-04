import argparse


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
    parser = argparse.ArgumentParser(description="Turing machine starter")
    parser.add_argument("rule_file", help="path to a rule file")
    parser.add_argument("input_tape", help="initial tape contents")
    args = parser.parse_args()

    rules = load_rules(args.rule_file)
    input_tape = args.input_tape

    # TODO: Build the simulator using rules and input_tape.
    parser.exit(1, "Simulator not implemented yet.\n")


if __name__ == "__main__":
    main()
