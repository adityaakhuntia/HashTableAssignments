import java.util.*;

class TokenBucket{

    int tokens;
    long lastRefill;

    TokenBucket(int tokens){
        this.tokens=tokens;
        this.lastRefill=System.currentTimeMillis();
    }
}

public class Problem6_RateLimiter {

    static HashMap<String,TokenBucket> clients = new HashMap<>();

    public static void main(String[] args){

        checkRateLimit("abc123");
        checkRateLimit("abc123");
    }

    static void checkRateLimit(String client){

        clients.putIfAbsent(client,new TokenBucket(5));

        TokenBucket bucket = clients.get(client);

        if(bucket.tokens>0){
            bucket.tokens--;
            System.out.println("Allowed. Remaining: "+bucket.tokens);
        }
        else{
            System.out.println("Rate limit exceeded");
        }
    }
}