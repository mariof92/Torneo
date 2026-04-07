package TorneoAdEliminazione;

public class Squadra {
    private String nome;

    public Squadra(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome;
    }
}
