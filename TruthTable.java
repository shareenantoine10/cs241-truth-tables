import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TruthTable {

    // Print the required header line with name, ID 24770719, keyword, and current clock time
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // Reject unknown characters, skip spaces, and turn each symbol into a single-letter token
    static List<String> tokenize(String expr) {
        String allowed = "ABCDEFGHIJKLMNOPQRSTUVWXYZ&|>=()' ";
        List<String> tokens = new ArrayList<String>();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (allowed.indexOf(c) == -1) {
                throw new IllegalArgumentException("Invalid character: " + c);
            }
            if (!Character.isWhitespace(c)) {
                tokens.add(String.valueOf(c));
            }
        }
        return tokens;
    }

    // Build all 2^n truth-value rows starting with all true and ending with all false
    static List<List<Boolean>> makeRows(int n) {
        List<List<Boolean>> rows = new ArrayList<List<Boolean>>();
        rows.add(new ArrayList<Boolean>());

        for (int step = 0; step < n; step++) {
            List<List<Boolean>> expanded = new ArrayList<List<Boolean>>();
            for (int r = 0; r < rows.size(); r++) {
                List<Boolean> tRow = new ArrayList<Boolean>(rows.get(r));
                tRow.add(Boolean.TRUE);
                expanded.add(tRow);
            }
            for (int r = 0; r < rows.size(); r++) {
                List<Boolean> fRow = new ArrayList<Boolean>(rows.get(r));
                fRow.add(Boolean.FALSE);
                expanded.add(fRow);
            }
            rows = expanded;
        }
        return rows;
    }

    // Evaluate '=' (biconditional) after evaluating both sides
    static boolean parseIff(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parseImp(tokens, idx, env);
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("=")) {
            idx[0]++;
            boolean right = parseImp(tokens, idx, env);
            left = (left == right);
        }
        return left;
    }

    // Evaluate '>' (implication) right-to-left by calling parseImp on the right side
    static boolean parseImp(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parseOr(tokens, idx, env);
        if (idx[0] < tokens.size() && tokens.get(idx[0]).equals(">")) {
            idx[0]++;
            boolean right = parseImp(tokens, idx, env);
            return (!left) || right;
        }
        return left;
    }

    // Evaluate '|' (logical OR)
    static boolean parseOr(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parseAnd(tokens, idx, env);
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("|")) {
            idx[0]++;
            boolean right = parseAnd(tokens, idx, env);
            left = left || right;
        }
        return left;
    }

    // Evaluate '&' (logical AND)
    static boolean parseAnd(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parsePrimary(tokens, idx, env);
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("&")) {
            idx[0]++;
            boolean right = parsePrimary(tokens, idx, env);
            left = left && right;
        }
        return left;
    }

    // Read a single letter or parenthesized expression, then flip for every trailing '\''
    static boolean parsePrimary(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        String tok = tokens.get(idx[0]);
        boolean val;
        if (tok.equals("(")) {
            idx[0]++;
            val = parseIff(tokens, idx, env);
            idx[0]++; // move past ')'
        } else {
            idx[0]++;
            val = env.get(tok);
        }
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("'")) {
            idx[0]++;
            val = !val;
        }
        return val;
    }

    // Label the formula based on how many rows evaluated to true
    static String classify(int trueCount, int totalCount) {
        if (trueCount == totalCount) {
            return "tautology";
        }
        if (trueCount == 0) {
            return "contradiction";
        }
        return "contingency";
    }

    // Sort unique variables, print the column headers and rows, and summarize the result
    static void runFormula(String expr) {
        List<String> tokens = tokenize(expr);
        Set<String> varSet = new HashSet<String>();
        for (int i = 0; i < tokens.size(); i++) {
            String t = tokens.get(i);
            if (t.length() == 1 && t.charAt(0) >= 'A' && t.charAt(0) <= 'Z') {
                varSet.add(t);
            }
        }
        List<String> vars = new ArrayList<String>(varSet);
        Collections.sort(vars);

        List<List<Boolean>> rows = makeRows(vars.size());
        int trueCount = 0;

        System.out.println("Formula: " + expr);
        String header = "";
        for (int i = 0; i < vars.size(); i++) {
            header += vars.get(i) + " | ";
        }
        header += expr;
        System.out.println(header);

        for (int r = 0; r < rows.size(); r++) {
            Map<String, Boolean> env = new HashMap<String, Boolean>();
            String line = "";
            for (int c = 0; c < vars.size(); c++) {
                boolean b = rows.get(r).get(c);
                env.put(vars.get(c), b);
                line += (b ? "T" : "F") + " | ";
            }
            int[] idx = new int[]{0};
            boolean out = parseIff(tokens, idx, env);
            if (out) {
                trueCount++;
            }
            line += (out ? "T" : "F");
            System.out.println(line);
        }
        System.out.println("True rows: " + trueCount + " / " + rows.size());
        System.out.println("Classification: " + classify(trueCount, rows.size()));
        System.out.println();
    }

    public static void main(String[] args) {
        printBanner("CURRENT_KEYWORD");

        // Staged checks plus all six standard table formulas
        String[] draftTests = {
            "A",
            "A'",
            "A & B",
            "((A > B) & A) > B",
            "A & A'",
            "(A | B) > C",
            "((A > B) & (B > C)) > (A > C)",
            "(A > B) = (B' > A')",
            "(A > B) > (B > A)"
        };

        for (int i = 0; i < draftTests.length; i++) {
            runFormula(draftTests[i]);
        }
    }
}