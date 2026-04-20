package esercizioCollection.src;


import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
       
        List<Gioco> listaGiochi = new ArrayList<>();

listaGiochi.add(new Gioco("Zelda", 95));
listaGiochi.add(new Gioco("Call of Duty black ops", 88));
listaGiochi.add(new Gioco("FIFA 17", 72));
listaGiochi.add(new Gioco("Dark Souls", 91));
listaGiochi.add(new Gioco("Cyberpunk 2077", 79));

List<Gioco> giochiAltiPunteggi = new ArrayList<>();
    
for (Gioco g : listaGiochi) {
    if (g.getPunteggio() > 80) {
        giochiAltiPunteggi.add(g);
    }
}

System.out.println("Giochi con punteggio > 90:");
for (Gioco g : giochiAltiPunteggi) {
    System.out.println(g);
}




}
}
