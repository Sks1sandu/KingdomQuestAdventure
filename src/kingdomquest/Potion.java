
package kingdomquest;

/**
 *
 * @author MK
 */
public class Potion implements java.io.Serializable{
    
    private static final long serialVersionUID = 1L;
    
     private String name;
    private int healingAmount;

    public Potion(String name, int healingAmount) {
        this.name = name;
        this.healingAmount = healingAmount;
    }

    public String getName() {
        return name;
    }

    public int getHealingAmount() {
        return healingAmount;
    }

    @Override
    public String toString() {
        return name + " (heals " + healingAmount + " HP)";
    }
}
