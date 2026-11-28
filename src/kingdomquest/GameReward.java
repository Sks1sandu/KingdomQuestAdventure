
package kingdomquest;

/**
 *
 * @author MK
 */
public class GameReward<T> {
    
     private T reward;

    public GameReward(T reward) {
        this.reward = reward;
    }

    public T getReward() {
        return reward;
    }

    public void setReward(T reward) {
        this.reward = reward;
    }
}
