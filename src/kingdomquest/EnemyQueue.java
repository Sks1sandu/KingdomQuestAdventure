
package kingdomquest;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author MK
 */
public class EnemyQueue {
    
    private Queue<Enemy> enemies = new LinkedList<>();

    public void addEnemy(Enemy enemy) {
        enemies.offer(enemy);
        System.out.println(enemy.getName() + " added to the enemy queue.");
    }

    public Enemy getNextEnemy() {
        return enemies.poll();
    }

    public boolean hasEnemies() {
        return !enemies.isEmpty();
    }

    public void displayQueue() {
        System.out.println("\n========== UPCOMING ENEMIES ==========");

        if (enemies.isEmpty()) {
            System.out.println("No enemies waiting.");
            return;
        }

        for (Enemy enemy : enemies) {
            System.out.println(enemy.getName());
        }
    }
}
