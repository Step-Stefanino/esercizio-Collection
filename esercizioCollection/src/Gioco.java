package esercizioCollection.src;

public class Gioco {
    private String nome;
    private int punteggio;

    public Gioco(String nome, int punteggio) {
        this.nome = nome;
        this.punteggio = punteggio;
    }

    public String getNome() {
        return nome;
    }

    public int getPunteggio() {
        return punteggio;
    }

    @Override
    public String toString() {
        return nome + " (" + punteggio + ")";
    }
}
