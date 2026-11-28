
package kingdomquest;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author MK
 */
public class EnemyStatistics {
    
    private Map<String, Integer> defeatCounts = new HashMap<>();

    public void recordDefeat(String enemyName) {
        defeatCounts.put(
                enemyName,
                defeatCounts.getOrDefault(enemyName, 0) + 1
        );
    }

    public void displayStatistics() {
        System.out.println("\n========== ENEMY STATISTICS ==========");

        if (defeatCounts.isEmpty()) {
            System.out.println("No enemies defeated yet.");
            return;
        }

        for (Map.Entry<String, Integer> entry : defeatCounts.entrySet()) {
            System.out.println(
                    entry.getKey() + ": " + entry.getValue() + " defeat(s)"
            );
        }
    }
}
