import java.util.*;

public class UsernameChecker {

    // Stores username -> userId
    private Map<String, Integer> usernameToUserId;

    // Tracks how many times a username was attempted
    private Map<String, Integer> usernameAttempts;

    public UsernameChecker() {
        usernameToUserId = new HashMap<>();
        usernameAttempts = new HashMap<>();
    }

    // Check if username is available
    public boolean checkAvailability(String username) {

        // Track attempt frequency
        usernameAttempts.put(username,
                usernameAttempts.getOrDefault(username, 0) + 1);

        return !usernameToUserId.containsKey(username);
    }

    // Register a username
    public boolean register(String username, int userId) {

        if (usernameToUserId.containsKey(username)) {
            return false;
        }

        usernameToUserId.put(username, userId);
        return true;
    }

    // Suggest alternative usernames
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String candidate = username + i;

            if (!usernameToUserId.containsKey(candidate)) {
                suggestions.add(candidate);
            }
        }

        String candidate = username + "_official";
        if (!usernameToUserId.containsKey(candidate)) {
            suggestions.add(candidate);
        }

        return suggestions;
    }

    // Get most attempted username
    public String getMostAttempted() {

        String result = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : usernameAttempts.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                result = entry.getKey();
            }
        }

        return result + " (" + max + " attempts)";
    }

    // Demo
    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();

        checker.register("john_doe", 101);
        checker.register("alice", 102);

        System.out.println(checker.checkAvailability("john_doe")); // false
        System.out.println(checker.checkAvailability("jane_smith")); // true

        System.out.println(checker.suggestAlternatives("john_doe"));

        checker.checkAvailability("admin");
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");

        System.out.println(checker.getMostAttempted());
    }
}