import java.util.*;

public class Problem1_UsernameChecker {

    public static void main(String[] args) {

        HashMap<String,Integer> users = new HashMap<>();
        HashMap<String,Integer> attempts = new HashMap<>();

        users.put("john_doe",1);
        users.put("admin",2);

        String username = "john_doe";

        attempts.put(username, attempts.getOrDefault(username,0)+1);

        if(users.containsKey(username)){
            System.out.println("Username taken");

            System.out.println("Suggestions:");
            System.out.println(username+"1");
            System.out.println(username+"2");
            System.out.println(username+"_123");
        }
        else{
            System.out.println("Username available");
        }

        System.out.println("Attempts: "+attempts);
    }
}