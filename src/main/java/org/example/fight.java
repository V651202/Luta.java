package org.example.UFC;

import java.util.ArrayList;
import java.util.Random;

public class fight {
    public static void main(String[] args) {

        Random random = new Random();

        // ============================
        // LUTADORES REAIS
        // ============================
        fighter f1 = new fighter("Jon Jones", "USA", 36, 113f, 1.93f, 27, 1, 0);
        fighter f2 = new fighter("Anderson Silva", "Brazil", 48, 84f, 1.88f, 34, 11, 0);
        fighter f3 = new fighter("Khabib Nurmagomedov", "Russia", 35, 70f, 1.78f, 29, 0, 0);
        fighter f4 = new fighter("Conor McGregor", "Ireland", 35, 70f, 1.75f, 22, 6, 0);
        fighter f5 = new fighter("Israel Adesanya", "Nigeria", 34, 83.9f, 1.93f, 24, 3, 0);
        fighter f6 = new fighter("Francis Ngannou", "Cameroon", 37, 119f, 1.93f, 17, 3, 0);

        ArrayList<fighter> card = new ArrayList<>();
        card.add(f1); card.add(f2); card.add(f3);
        card.add(f4); card.add(f5); card.add(f6);

        // ============================
        // INTRO ÉPICA UFC 6
        // ============================
        System.out.println("\n====================================================");
        System.out.println("🔥🔥🔥  WELCOME TO UFC 6: CLASH OF TITANS  🔥🔥🔥");
        System.out.println("====================================================");
        System.out.println("Tonight... legends rise, heroes fall, and destiny is written in blood and sweat.\n");

        delay();

        // ============================
        // CARD DE LUTADORES
        // ============================
        System.out.println("TONIGHT'S FULL ROSTER:\n");
        for (fighter f : card) {
            System.out.println("• " + f.getName() + "  [" + f.getCategory() + "]");
        }

        System.out.println("\n============================");
        System.out.println("🔥 FIGHTER PRESENTATIONS 🔥");
        System.out.println("============================\n");

        for (fighter f : card) {
            f.presentation();
            System.out.println();
        }

        delay();

        // ============================
        // CARD PRELIMINAR – DUAS LUTAS
        // ============================
        System.out.println("\n======================================");
        System.out.println("🥊 PRELIMINARY CARD – EARLY FIGHTS 🥊");
        System.out.println("======================================\n");

        for (int i = 0; i < 2; i++) {
            fighter a = getRandom(card, random);
            fighter b = getRandomDifferent(card, random, a);

            fightNight(a, b, random);
        }

        // ============================
        // CARD PRINCIPAL – TRÊS LUTAS
        // ============================
        System.out.println("\n======================================");
        System.out.println("🔥🔥 MAIN CARD – THE REAL CHAOS 🔥🔥");
        System.out.println("======================================\n");

        for (int i = 0; i < 3; i++) {
            fighter a = getRandom(card, random);
            fighter b = getRandomDifferent(card, random, a);

            fightNight(a, b, random);
        }

        // ============================
        // TITLE FIGHT – OS 2 COM MAIS VITÓRIAS
        // ============================
        System.out.println("\n======================================");
        System.out.println("🏆 TITLE FIGHT – UNDISPUTED UFC CHAMPION 🏆");
        System.out.println("======================================\n");

        card.sort((x, y) -> y.getVictories() - x.getVictories());

        fighter champion = card.get(0);
        fighter challenger = card.get(1);

        System.out.println("Tonight's title match:");
        System.out.println("🥇 Champion: " + champion.getName());
        System.out.println("🥈 Challenger: " + challenger.getName() + "\n");

        fightNight(champion, challenger, random);

        // ============================
        // ENTREVISTA FINAL
        // ============================
        System.out.println("\n======================================");
        System.out.println("🎤 POST-FIGHT INTERVIEW");
        System.out.println("======================================\n");

        fighter winner = (champion.getVictories() >= challenger.getVictories()) ? champion : challenger;

        interview(winner);

        // ============================
        // RANKING FINAL
        // ============================
        System.out.println("\n===============================");
        System.out.println("🏆 FINAL POWER RANKING 🏆");
        System.out.println("===============================\n");

        card.sort((x, y) -> y.getVictories() - x.getVictories());

        int pos = 1;
        for (fighter f : card) {
            System.out.println(pos + "º - " + f.getName() + " | Wins: " + f.getVictories());
            pos++;
        }

        System.out.println("\n🔥 EVENT FINISHED — SEE YOU AT UFC 7! 🔥\n");
    }

    // ============================
    // FUNÇÕES AUXILIARES
    // ============================

    public static fighter getRandom(ArrayList<fighter> list, Random r) {
        return list.get(r.nextInt(list.size()));
    }

    public static fighter getRandomDifferent(ArrayList<fightker> list, Random r, fighter a) {
        fighter b = a;
        while (b == a) {
            b = list.get(r.nextInt(list.size()));
        }
        return b;
    }

    public static void fightNight(fighter a, fighter b, Random random) {
        System.out.println("🔥 " + a.getName() + " VS " + b.getName() + " 🔥");

        String[] narrador = {
                "WHAT A MONSTER!",
                "UNBELIEVABLE POWER!",
                "THE CROWD IS GOING WILD!",
                "THIS IS A WAR!",
                "PURE VIOLENCE!"
        };

        int result = random.nextInt(3);

        switch (result) {
            case 0:
                System.out.println("💥 " + a.getName().toUpperCase() + " WINS!!!");
                a.win();
                b.lose();
                break;
            case 1:
                System.out.println("💥 " + b.getName().toUpperCase() + " WINS!!!");
                b.win();
                a.lose();
                break;
            case 2:
                System.out.println("🤝 IT'S A DRAW!");
                a.draw();
                b.draw();
                break;
        }

        System.out.println("🎙️ NARRATOR: " + narrador[random.nextInt(narrador.length)]);
        System.out.println();
        delay();
    }

    public static void interview(fighter f) {
        String[] frases = {
                "I told everyone I would do this!",
                "Nobody can stop me now!",
                "This is my destiny!",
                "Respect to my opponent.",
                "The belt is mine FOREVER!"
        };

        System.out.println("🎤 " + f.getName() + ": \"" + frases[new Random().nextInt(frases.length)] + "\"\n");
    }

    public static void delay() {
        try { Thread.sleep(600); } catch (Exception ignored) {}
    }
}
