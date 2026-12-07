import java.io.IOException;
import java.util.ArrayList;

public class Turing {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("Usage: java Turing <rule-file> <input-tape>");
            System.exit(1);
        }

        ArrayList<String[]> rules = Rules.load(args[0]);
        int rulePointer = 0;
        String inputTape = args[1];
        int headPosition = 0;

        // TODO: Build the simulator using rules and inputTape.
        System.out.println(inputTape);
        System.out.println("The rule table is: " + java.util.Arrays.deepToString(rules.toArray()));
        System.out.println("The input tape is: " + formatTape(inputTape, headPosition));
        System.out.println("The first rule in the table is " + java.util.Arrays.toString(rules.get(rulePointer)));
    }

    private static String formatTape(String inputTape, int headPosition) {
    StringBuilder output = new StringBuilder();
    for (int i = 0; i < headPosition; i++) {
        output.append(inputTape.charAt(i));
        output.append(' ');
    }
    output.append('[').append(inputTape.charAt(headPosition)).append(']');
    output.append(' ');
    for (int i = headPosition + 1; i < inputTape.length(); i++) {
        output.append(inputTape.charAt(i));
        output.append(' ');
    }
    return output.toString();
}
}
