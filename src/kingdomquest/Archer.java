package kingdomquest;

/**
 *
 * @author MK
 */
public class Archer extends Hero {

    public Archer(String name) {
        super(name, 100, 50);
    }

    @Override
    public int attack() {
        int damage = 20;

        if (getWeapon() != null) {
            damage += getWeapon().getDamageBonus();
        }

        return damage;
    }

    @Override
    public HeroType getHeroType() {
        return HeroType.ARCHER;
    }
}
