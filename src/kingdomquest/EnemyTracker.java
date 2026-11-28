
package kingdomquest;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author MK
 */
public class EnemyTracker {
    
     private Set<String> defeatedEnemies = new HashSet<>();

    public void addDefeatedEnemy(String enemyName) {
        defeatedEnemies.add(enemyName);
    }

    public void displayDefeatedEnemies() {
        System.out.println("\n========== DEFEATED ENEMIES ==========");

        if (defeatedEnemies.isEmpty()) {
            System.out.println("No enemies defeated yet.");
        } else {
            for (String enemy : defeatedEnemies) {
                System.out.println(enemy);
            }
        }
    }
}
