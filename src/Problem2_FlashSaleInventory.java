import java.util.*;

public class Problem2_FlashSaleInventory {

    static HashMap<String,Integer> stock = new HashMap<>();
    static LinkedList<Integer> waitingList = new LinkedList<>();

    public static void main(String[] args) {

        stock.put("IPHONE15",3);

        purchaseItem("IPHONE15",101);
        purchaseItem("IPHONE15",102);
        purchaseItem("IPHONE15",103);
        purchaseItem("IPHONE15",104);

        System.out.println("Waiting List: "+waitingList);
    }

    public static synchronized void purchaseItem(String product,int userId){

        if(stock.get(product)>0){
            stock.put(product,stock.get(product)-1);
            System.out.println("User "+userId+" purchased item. Remaining: "+stock.get(product));
        }
        else{
            waitingList.add(userId);
            System.out.println("User "+userId+" added to waiting list");
        }
    }
}