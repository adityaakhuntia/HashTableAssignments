import java.util.*;

public class Problem10_MultiLevelCache {

    static HashMap<String,String> L1 = new HashMap<>();
    static HashMap<String,String> L2 = new HashMap<>();

    public static void main(String[] args){

        L2.put("video123","VideoData");

        getVideo("video123");
        getVideo("video123");
    }

    static void getVideo(String id){

        if(L1.containsKey(id)){
            System.out.println("L1 HIT");
        }
        else if(L2.containsKey(id)){
            System.out.println("L2 HIT -> Promoted to L1");
            L1.put(id,L2.get(id));
        }
        else{
            System.out.println("DB HIT");
        }
    }
}