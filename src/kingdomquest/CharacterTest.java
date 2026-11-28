
package kingdomquest;

/**
 *
 * @author MK
 */
public class CharacterTest {
    public void testHeroes() {

        Hero warrior = new Warrior("Arthur");
        Hero archer = new Archer("Robin");
        Hero wizard = new Wizard("Merlin");

        System.out.println("=== HERO TEST ===");

        warrior.displayStatus();
        System.out.println("Attack Damage: " + warrior.attack());

        System.out.println();

        archer.displayStatus();
        System.out.println("Attack Damage: " + archer.attack());

        System.out.println();

        wizard.displayStatus();
        System.out.println("Attack Damage: " + wizard.attack());
    }
}
