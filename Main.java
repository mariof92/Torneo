package TorneoAdEliminazione;

public class Main {
    public static void main(String[] args) {
        Torneo torneo = new Torneo();

        System.out.println("---Ottavi di Finale---");
        torneo.partita();
        System.out.println("---Quarti di Finale---");
        torneo.partita();
        System.out.println("---Semifinale---");
        torneo.partita();
        System.out.println("---Finale---");
        torneo.partita();

        System.out.println("------");
        torneo.vincitriceTorneo();
    }
}
