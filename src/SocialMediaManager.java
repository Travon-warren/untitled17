import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * ============================================
 *  Social Media Contacts Manager — Activity
 * ============================================
 *
 * You are building a contact management system for a social media app!
 *
 * The system uses:
 *   - A Set to track blocked users (unique, no duplicates)
 *   - A Map to store user profiles (username → display name)
 *   - A Map to track follower counts (username → count)
 *
 * Skills practiced:
 *   - HashSet: add, remove, contains
 *   - HashMap: put, get, containsKey, getOrDefault, entrySet
 *   - TreeSet: sorted iteration
 *   - Iterating Sets and Maps with for-each loops
 *
 * Complete the TODO sections below. Each TODO has instructions
 * and hints. The main() method at the bottom tests your work.
 *
 * Reference your guided notes from yesterday if you get stuck!
 */
public class SocialMediaManager {

    // ============================================
    // DATA FIELDS
    // ============================================
    private Map<String, String> profiles;       // username → display name
    private Map<String, Integer> followerCounts; // username → follower count
    private Set<String> blockedUsers;           // set of blocked usernames


    // ============================================
    // TODO #1: Constructor — Initialize Collections
    // ============================================
    public SocialMediaManager() {
        profiles = new HashMap<>();
        followerCounts = new HashMap<>();
        blockedUsers = new HashSet<>();
    }


    // ============================================
    // TODO #2: Register a New User
    // ============================================
    public void registerUser(String username, String displayName) {
        if (profiles.containsKey(username)) {
            System.out.println("Username '" + username + "' is already taken.");
            return;
        }

        profiles.put(username, displayName);
        followerCounts.put(username, 0);
    }


    // ============================================
    // TODO #3: Get Display Name (with safe lookup)
    // ============================================
    public String getDisplayName(String username) {
        return profiles.getOrDefault(username, "Unknown User");
    }


    // ============================================
    // TODO #4: Add Followers
    // ============================================
    public void addFollowers(String username, int amount) {
        int current = followerCounts.getOrDefault(username, 0);
        followerCounts.put(username, current + amount);
    }


    // ============================================
    // TODO #5: Block and Unblock Users
    // ============================================
    public void blockUser(String username) {
        blockedUsers.add(username);
        System.out.println(username + " has been blocked.");
    }

    public void unblockUser(String username) {
        blockedUsers.remove(username);
        System.out.println(username + " has been unblocked.");
    }

    public boolean isBlocked(String username) {
        return blockedUsers.contains(username);
    }


    // ============================================
    // TODO #6: Print All Profiles (Map iteration)
    // ============================================
    public void printAllProfiles() {
        System.out.println("═══ All Registered Users ═══");

        for (Map.Entry<String, String> entry : profiles.entrySet()) {
            String username = entry.getKey();
            String displayName = entry.getValue();
            int followers = followerCounts.getOrDefault(username, 0);

            System.out.println("@" + username + " — " + displayName +
                    " (" + followers + " followers)");
        }
    }


    // ============================================
    // TODO #7: Get Top Users (sorted by username)
    // ============================================
    public Set<String> getTopUsers(int minFollowers) {
        Set<String> result = new TreeSet<>();

        for (Map.Entry<String, Integer> entry : followerCounts.entrySet()) {
            if (entry.getValue() > minFollowers) {
                result.add(entry.getKey());
            }
        }

        return result;
    }


    // ============================================
    // MAIN METHOD — Tests your code!
    // ============================================
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════");
        System.out.println("   Social Media Manager — Tests    ");
        System.out.println("════════════════════════════════════");
        System.out.println();

        SocialMediaManager manager = new SocialMediaManager();

        // --- Test TODO #2: Register Users ---
        System.out.println("► Registering users...");
        manager.registerUser("alice_dev", "Alice Johnson");
        manager.registerUser("bob_codes", "Bob Smith");
        manager.registerUser("charlie_ui", "Charlie Brown");
        manager.registerUser("diana_data", "Diana Prince");
        manager.registerUser("evan_ml", "Evan Lee");
        manager.registerUser("alice_dev", "Alice Clone");
        System.out.println();

        // --- Test TODO #3: Get Display Name ---
        System.out.println("► Looking up display names...");
        System.out.println("alice_dev → " + manager.getDisplayName("alice_dev"));
        System.out.println("unknown   → " + manager.getDisplayName("unknown"));
        System.out.println();

        // --- Test TODO #4: Add Followers ---
        System.out.println("► Adding followers...");
        manager.addFollowers("alice_dev", 1500);
        manager.addFollowers("bob_codes", 800);
        manager.addFollowers("charlie_ui", 2300);
        manager.addFollowers("diana_data", 450);
        manager.addFollowers("evan_ml", 1200);
        manager.addFollowers("alice_dev", 200);
        System.out.println("Alice's followers after update: should be 1700");
        System.out.println();

        // --- Test TODO #5: Block/Unblock ---
        System.out.println("► Testing block system...");
        manager.blockUser("troll_account");
        manager.blockUser("spam_bot");
        System.out.println("Is troll_account blocked? " + manager.isBlocked("troll_account"));
        System.out.println("Is alice_dev blocked?      " + manager.isBlocked("alice_dev"));
        manager.unblockUser("spam_bot");
        System.out.println("Is spam_bot still blocked?  " + manager.isBlocked("spam_bot"));
        System.out.println();

        // --- Test TODO #6: Print All Profiles ---
        System.out.println("► Printing all profiles...");
        manager.printAllProfiles();
        System.out.println();

        // --- Test TODO #7: Get Top Users ---
        System.out.println("► Users with > 1000 followers (sorted):");
        Set<String> topUsers = manager.getTopUsers(1000);
        for (String user : topUsers) {
            System.out.println("  ⭐ @" + user);
        }
        System.out.println();

        System.out.println("════════════════════════════════════");
        System.out.println("        Tests Complete!             ");
        System.out.println("════════════════════════════════════");
    }
}
