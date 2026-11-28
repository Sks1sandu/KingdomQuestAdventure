package kingdomquest;

/**
 *
 * @author MK
 */
public class Weapon implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    static {
        System.out.println("Weapon system initialized.");
    }

    {
        System.out.println("Creating a weapon...");
    }

    private String name;
    private int damageBonus;

    public Weapon(String name, int damageBonus) {
        this.name = name;
        this.damageBonus = damageBonus;
    }

    public String getName() {
        return name;
    }

    public int getDamageBonus() {
        return damageBonus;
    }

    public void displayWeapon() {
        System.out.println("Weapon: " + name);
        System.out.println("Damage Bonus: +" + damageBonus);
    }

    @Override
    public String toString() {
        return name + " (+" + damageBonus + " damage)";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Weapon other = (Weapon) obj;

        return damageBonus == other.damageBonus
                && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, damageBonus);
    }

    public void displayWeapon(String ownerName) {
        System.out.println(ownerName + "'s weapon: " + name
                + " (+" + damageBonus + " damage)");
    }

    public void displayWeapon(boolean showBonus) {
        if (showBonus) {
            System.out.println(name + " (+" + damageBonus + " damage)");
        } else {
            System.out.println(name);
        }
    }
}
