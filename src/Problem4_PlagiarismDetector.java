import java.util.*;

public class Problem4_PlagiarismDetector {

    public static void main(String[] args){

        String doc1 = "java is easy and powerful";
        String doc2 = "java is powerful language";

        String[] words1 = doc1.split(" ");
        String[] words2 = doc2.split(" ");

        HashSet<String> set = new HashSet<>(Arrays.asList(words1));

        int match=0;

        for(String w:words2){
            if(set.contains(w)){
                match++;
            }
        }

        double similarity = (match*100.0)/words2.length;

        System.out.println("Similarity: "+similarity+"%");
    }
}