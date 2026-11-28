
package kingdomquest;

/**
 *
 * @author MK
 */
public class Enemy extends Character {
    
    private static final long serialVersionUID = 1L;
    
    private int attackDamage;
    private int experienceReward;

    public Enemy(String name, int health, int attackDamage,
                 int experienceReward) {

        super(name, health);

        this.attackDamage = attackDamage;
        this.experienceReward = experienceReward;
    }

    @Override
    public int attack() {
        return attackDamage;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("Attack Damage: " + attackDamage);
    }
}
