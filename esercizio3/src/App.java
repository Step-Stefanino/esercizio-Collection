package esercizio3.src;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class App {
    public static void main(String[] args) {
    List<String> persone = new ArrayList<>();
    persone.add("Marco");
    persone.add("Giulia");
    persone.add("Marco");
    persone.add("Luca");
    persone.add("Giulia");
    
   
    HashSet<String> noDuplicate= new HashSet<>(persone);

    System.out.println(noDuplicate);
    
    }
}
