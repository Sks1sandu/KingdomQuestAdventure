package kingdomquest;

/**
 *
 * @author MK
 */
public class Wizard extends Hero {

    public Wizard(String name) {
        super(name, 80, 100);
    }

    @Override
    public int attack() {
        int damage = 35;

        if (getWeapon() != null) {
            damage += getWeapon().getDamageBonus();
        }

        return damage;
    }

    @Override
    public HeroType getHeroType() {
        return HeroType.WIZARD;
    }
}
