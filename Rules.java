import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Rules {
    // Each array contains: state, read, write, move, next state.
    public static List<String[]> load(String filename) throws IOException {
        List<String[]> rules = new ArrayList<String[]>();
        try (BufferedReader in = Files.newBufferedReader(
                Paths.get(filename), StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = in.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                String[] rule = line.split("\\s+");
                if (rule.length != 5) {
                    throw new IOException("Expected five words on line " + lineNumber
                            + " of " + filename);
                }
                rules.add(rule);
            }
        }
        return rules;
    }
}
