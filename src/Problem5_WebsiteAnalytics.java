import java.util.*;

public class Problem5_WebsiteAnalytics {

    public static void main(String[] args){

        HashMap<String,Integer> pageViews = new HashMap<>();
        HashMap<String,HashSet<String>> uniqueVisitors = new HashMap<>();

        processEvent("/home","user1");
        processEvent("/home","user2");
        processEvent("/about","user1");

        System.out.println("Page Views: "+pageViews);
        System.out.println("Unique Visitors: "+uniqueVisitors);
    }

    static HashMap<String,Integer> pageViews = new HashMap<>();
    static HashMap<String,HashSet<String>> uniqueVisitors = new HashMap<>();

    static void processEvent(String url,String user){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(user);
    }
}