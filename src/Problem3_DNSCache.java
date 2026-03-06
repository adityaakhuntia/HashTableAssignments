import java.util.*;

class DNSEntry{
    String ip;
    long expiry;

    DNSEntry(String ip,long ttl){
        this.ip = ip;
        this.expiry = System.currentTimeMillis()+ttl;
    }
}

public class Problem3_DNSCache {

    static HashMap<String,DNSEntry> cache = new HashMap<>();

    public static void main(String[] args){

        resolve("google.com");
        resolve("google.com");
    }

    static void resolve(String domain){

        if(cache.containsKey(domain)){
            DNSEntry entry = cache.get(domain);

            if(System.currentTimeMillis() < entry.expiry){
                System.out.println("Cache HIT: "+entry.ip);
                return;
            }
        }

        String newIP="172.217.14.206";
        cache.put(domain,new DNSEntry(newIP,5000));

        System.out.println("Cache MISS -> "+newIP);
    }
}