import java.io.IOException;
import java.util.ArrayList;

public class Turing {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("Usage: java Turing <rule-file> <input-tape>");
            System.exit(1);
        }

        ArrayList<String[]> rules = Rules.load(args[0]);
        String inputTape = args[1];

        // TODO: Build the simulator using rules and inputTape.
        System.err.println("Simulator not implemented yet.");
        System.exit(1);
    }
}
