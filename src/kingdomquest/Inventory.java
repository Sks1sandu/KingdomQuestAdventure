package kingdomquest;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MK
 */
public class Inventory implements java.io.Serializable{

    private static final long serialVersionUID = 1L;
    
    private List<Weapon> weapons;
    private List<Potion> potions;

    public Inventory() {
        weapons = new ArrayList<>();
        potions = new ArrayList<>();
    }

    public void addWeapon(Weapon weapon) {
        weapons.add(weapon);
        System.out.println(weapon.getName() + " added to inventory.");
    }

    public void displayInventory() {

        System.out.println("\n========== INVENTORY ==========");

        if (weapons.isEmpty() && potions.isEmpty()) {
            System.out.println("Your inventory is empty.");
            return;
        }

        System.out.println("\nWeapons:");

        if (weapons.isEmpty()) {
            System.out.println("No weapons.");
        } else {
            for (int i = 0; i < weapons.size(); i++) {
                System.out.println(
                        (i + 1) + ". " + weapons.get(i));
            }
        }

        System.out.println("\nHealth Potions:");

        if (potions.isEmpty()) {
            System.out.println("No health potions.");
        } else {
            for (int i = 0; i < potions.size(); i++) {
                System.out.println(
                        (i + 1) + ". " + potions.get(i));
            }
        }
    }

    public boolean hasWeapons() {
        return !weapons.isEmpty();
    }

    public void addPotion(Potion potion) {
        potions.add(potion);
        System.out.println(potion.getName()
                + " added to inventory.");
    }

    public boolean hasPotions() {
        return !potions.isEmpty();
    }

    public Potion usePotion() {
        if (potions.isEmpty()) {
            return null;
        }

        return potions.remove(0);
    }

}
