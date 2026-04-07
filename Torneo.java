package TorneoAdEliminazione;

import java.util.ArrayList;
import java.util.Random;

public class Torneo {
    ArrayList<Squadra> squadre = new ArrayList<>();
    ArrayList<Squadra> ancoraInGioco = new ArrayList<>();

    public Torneo() {
        squadre.add(new Squadra("Chicago Bulls"));
        squadre.add(new Squadra("Miami Heat"));
        squadre.add(new Squadra("Boston Celtics"));
        squadre.add(new Squadra("L.A. Lakers"));
        squadre.add(new Squadra("Phoenix Suns"));
        squadre.add(new Squadra("Golden State Warriors"));
        squadre.add(new Squadra("Orlando Magic"));
        squadre.add(new Squadra("Houston Rockets"));
        squadre.add(new Squadra("San Antonio Spurs"));
        squadre.add(new Squadra("Utah Jazz"));
        squadre.add(new Squadra("Washington Wizards"));
        squadre.add(new Squadra("Denver Nuggets"));
        squadre.add(new Squadra("L.A. Clippers"));
        squadre.add(new Squadra("Philadelphia 76ers"));
        squadre.add(new Squadra("Detroit Pistons"));
        squadre.add(new Squadra("Indiana Pacers"));
        ancoraInGioco.addAll(squadre);
    }

    public void partita() {
        Random random = new Random();
        ArrayList<Squadra> vincitori = new ArrayList<>();
        for (int i = 0; i < ancoraInGioco.size(); i += 2) {
            Squadra s1 = ancoraInGioco.get(i);
            Squadra s2 = ancoraInGioco.get(i + 1);
            int risultato = random.nextInt(2); //genera un numero tra 0 e 1. il 2 è escluso
            Squadra vincitore;
            if (risultato == 0) {
                vincitore = s1;
            } else {
                vincitore = s2;
            }
            System.out.println(s1 + " vs " + s2 + " → vince " + vincitore);
            vincitori.add(vincitore);
        }
        ancoraInGioco = vincitori;
    }

    public void vincitriceTorneo() {
        System.out.println("La squadra vincitrice del torneo è " + ancoraInGioco.get(0));
    }

}
