package kingdomquest;

/**
 *
 * @author MK
 */
public abstract class Hero extends Character {

    private static final long serialVersionUID = 1L;

    private int level;
    private int experience;
    private int mana;
    private Weapon weapon;
    private Inventory inventory;

    public Hero(String name, int health, int mana) {
        super(name, health);
        this.level = 1;
        this.experience = 0;
        this.mana = mana;
        this.inventory = new Inventory();
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public int getMana() {
        return mana;
    }

    public void gainExperience(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Experience cannot be negative."
            );
        }

        experience += amount;

        while (experience >= level * 100) {
            experience -= level * 100;
            level++;

            System.out.println(
                    getName() + " reached level " + level + "!"
            );
        }
    }

    public void useMana(int amount) throws InsufficientManaException {
        if (amount < 0) {
            throw new IllegalArgumentException(
                    "Mana amount cannot be negative.");
        }

        if (amount > mana) {
            throw new InsufficientManaException(
                    "Not enough mana! Available mana: " + mana);
        }

        mana -= amount;
    }

    public abstract HeroType getHeroType();

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("Hero Type: " + getHeroType());
        System.out.println("Level: " + level);
        System.out.println("Experience: " + experience);
        System.out.println("Mana: " + mana);
    }

    public void equipWeapon(Weapon weapon) {
        this.weapon = weapon;
        System.out.println("Equipped weapon: " + weapon.getName());
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void addWeaponToInventory(Weapon weapon) {
        inventory.addWeapon(weapon);
    }

    @Override
    public abstract int attack();

    public int attack(Enemy enemy) {
        int damage = attack();
        enemy.takeDamage(damage);
        return damage;
    }

    public int attack(Enemy... enemies) {
        int totalDamage = 0;

        for (Enemy enemy : enemies) {
            int damage = attack();
            enemy.takeDamage(damage);
            totalDamage += damage;
        }

        return totalDamage;
    }

    public Integer getExperienceAsObject() {
        Integer experienceObject = experience;
        return experienceObject;
    }

    public int getExperienceAsPrimitive() {
        Integer experienceObject = getExperienceAsObject();
        int experienceValue = experienceObject;
        return experienceValue;
    }

    public class SpecialAbility {

        private String abilityName;
        private int manaCost;

        public SpecialAbility(String abilityName, int manaCost) {
            this.abilityName = abilityName;
            this.manaCost = manaCost;
        }

        public void displayAbility() {
            System.out.println("Special Ability: " + abilityName);
            System.out.println("Mana Cost: " + manaCost);
        }
    }

}
