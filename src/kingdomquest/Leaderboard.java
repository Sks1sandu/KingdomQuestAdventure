package kingdomquest;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author MK
 */
public class Leaderboard {

    private List<Hero> heroes = new ArrayList<>();

    public void addHero(Hero hero) {
        if (hero != null) {
            for (Hero existingHero : heroes) {
                if (existingHero.getName().equalsIgnoreCase(hero.getName())) {
                    return;
                }
            }

            heroes.add(hero);
        }
    }

    public void displayLeaderboard() {
        heroes.sort(
                Comparator.comparingInt(Hero::getExperience).reversed()
        );

        System.out.println("\n========== LEADERBOARD ==========");

        if (heroes.isEmpty()) {
            System.out.println("No heroes on the leaderboard yet.");
            return;
        }

        int rank = 1;

        for (Hero hero : heroes) {
            System.out.println(
                    rank + ". " + hero.getName()
                    + " | Level: " + hero.getLevel()
                    + " | XP: " + hero.getExperience()
            );
            rank++;
        }
    }

}
