package kingdomquest;

/**
 *
 * @author MK
 */
public abstract class Character implements java.io.Serializable{
    
private static final long serialVersionUID = 1L;

    private String name;
    private int health;
    private int maxHealth;

    public Character(String name, int health) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException(
                    "Damage cannot be negative."
            );
        }

        health = Math.max(0, health - damage);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public abstract int attack();

    public void displayStatus() {
        System.out.println("Name: " + name);
        System.out.printf("Health: %d/%d%n", health, maxHealth);

    }

    public void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Healing amount cannot be negative.");
        }

        health = Math.min(maxHealth, health + amount);
    }

}
