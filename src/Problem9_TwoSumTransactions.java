import java.util.*;

public class Problem9_TwoSumTransactions {

    public static void main(String[] args){

        int[] arr={500,300,200};

        int target=500;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){

            int complement = target-arr[i];

            if(map.containsKey(complement)){
                System.out.println("Pair found: "+arr[i]+" "+complement);
                return;
            }

            map.put(arr[i],i);
        }

        System.out.println("No pair found");
    }
}