package kingdomquest;

/**
 *
 * @author MK
 */
public class Warrior extends Hero {

    public Warrior(String name) {
        super(name, 150, 30);
    }

    @Override
    public int attack() {
        int damage = 25;

        if (getWeapon() != null) {
            damage += getWeapon().getDamageBonus();
        }

        return damage;
    }

    @Override
    public HeroType getHeroType() {
        return HeroType.WARRIOR;
    }
}
