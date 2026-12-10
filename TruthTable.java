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

    // Print line 1 banner with name, student ID 24770719, active keyword, and system clock time
    static void printBanner(String keyword) {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("CS241 | Shareen Antoine | 24770719 | " + keyword + " | " + now);
    }

    // Check allowed characters, remove spaces, and return each symbol as a string token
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

    // Generate all 2^n rows from all T to all F using list expansion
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

    // Lowest precedence: '=' (if and only if)
    static boolean parseIff(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parseImp(tokens, idx, env);
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("=")) {
            idx[0]++;
            boolean right = parseImp(tokens, idx, env);
            left = (left == right);
        }
        return left;
    }

    // Right-associative implication: '>'
    static boolean parseImp(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parseOr(tokens, idx, env);
        if (idx[0] < tokens.size() && tokens.get(idx[0]).equals(">")) {
            idx[0]++;
            boolean right = parseImp(tokens, idx, env);
            return (!left) || right;
        }
        return left;
    }

    // Logical OR: '|'
    static boolean parseOr(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parseAnd(tokens, idx, env);
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("|")) {
            idx[0]++;
            boolean right = parseAnd(tokens, idx, env);
            left = left || right;
        }
        return left;
    }

    // Logical AND: '&'
    static boolean parseAnd(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        boolean left = parsePrimary(tokens, idx, env);
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("&")) {
            idx[0]++;
            boolean right = parsePrimary(tokens, idx, env);
            left = left && right;
        }
        return left;
    }

    // Read variable A-Z or parenthesized expression, verify ')', and apply trailing '\'' negations
    static boolean parsePrimary(List<String> tokens, int[] idx, Map<String, Boolean> env) {
        if (idx[0] >= tokens.size()) {
            throw new IllegalArgumentException("Unexpected end of expression");
        }
        String tok = tokens.get(idx[0]);
        boolean val;
        if (tok.equals("(")) {
            idx[0]++;
            val = parseIff(tokens, idx, env);
            if (idx[0] >= tokens.size() || !tokens.get(idx[0]).equals(")")) {
                throw new IllegalArgumentException("Missing closing parenthesis");
            }
            idx[0]++;
        } else if (tok.length() == 1 && tok.charAt(0) >= 'A' && tok.charAt(0) <= 'Z') {
            idx[0]++;
            val = env.get(tok);
        } else {
            throw new IllegalArgumentException("Unexpected token: " + tok);
        }
        while (idx[0] < tokens.size() && tokens.get(idx[0]).equals("'")) {
            idx[0]++;
            val = !val;
        }
        return val;
    }

    // Classify formula as tautology, contradiction, or contingency
    static String classify(int trueCount, int totalCount) {
        if (trueCount == totalCount) {
            return "tautology";
        }
        if (trueCount == 0) {
            return "contradiction";
        }
        return "contingency";
    }

    // Print header, truth rows, true-row count, and classification for one formula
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
            if (idx[0] != tokens.size()) {
                throw new IllegalArgumentException("Unexpected trailing token");
            }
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

        // Personal formula for ID ending in 0719: d1=0 (even -> &), d2=7 (odd -> =), d3=1 (odd -> &)
        String personalCase = "(A & B) = (C & A')";

        String[] allTests = {
            "A",
            "A'",
            "A & B",
            "((A > B) & A) > B",
            "A & A'",
            "(A | B) > C",
            "((A > B) & (B > C)) > (A > C)",
            "(A > B) = (B' > A')",
            "(A > B) > (B > A)",
            personalCase
        };

        for (int i = 0; i < allTests.length; i++) {
            runFormula(allTests[i]);
        }
    }
}