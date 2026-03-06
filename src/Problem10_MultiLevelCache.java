import java.util.*;

public class Problem1_UsernameChecker {

    static HashMap<String, Integer> users = new HashMap<>();
    static HashMap<String, Integer> attempts = new HashMap<>();

    public static boolean checkAvailability(String username) {
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);
        return !users.containsKey(username);
    }

    public static List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            suggestions.add(username + i);
        }

        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    public static String getMostAttempted() {
        String maxUser = "";
        int max = 0;

        for (String user : attempts.keySet()) {
            if (attempts.get(user) > max) {
                max = attempts.get(user);
                maxUser = user;
            }
        }

        return maxUser + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        users.put("john_doe", 1);
        users.put("admin", 2);

        System.out.println("Check john_doe → " + checkAvailability("john_doe"));
        System.out.println("Check jane_smith → " + checkAvailability("jane_smith"));

        System.out.println("Suggestions: " + suggestAlternatives("john_doe"));

        checkAvailability("admin");
        checkAvailability("admin");

        System.out.println("Most attempted: " + getMostAttempted());
    }
}