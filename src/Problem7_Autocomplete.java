import java.util.*;

public class Problem7_Autocomplete {

    public static void main(String[] args){

        HashMap<String,Integer> queries = new HashMap<>();

        queries.put("java tutorial",100);
        queries.put("javascript",80);
        queries.put("java download",60);

        search("jav",queries);
    }

    static void search(String prefix,HashMap<String,Integer> queries){

        for(String q:queries.keySet()){
            if(q.startsWith(prefix)){
                System.out.println(q+" ("+queries.get(q)+")");
            }
        }
    }
}