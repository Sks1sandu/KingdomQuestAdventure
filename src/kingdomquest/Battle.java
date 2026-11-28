package kingdomquest;

import java.util.Scanner;

/**
 *
 * @author MK
 */
public class Battle {

    private Scanner scanner = new Scanner(System.in);

    public void startBattle(Hero hero, Enemy enemy, Quest quest) {

        quest.start();
        BattleSummary summary = new BattleSummary();
        GameLogger logger = new GameLogger();

        summary.addLine(hero.getName() + " encountered " + enemy.getName() + ".");
        summary.addLine("Battle started.");

        logger.logEvent(hero.getName() + " encountered " + enemy.getName() + ".");
        logger.logEvent("Battle started.");

        System.out.println("\n========== BATTLE START ==========");
        System.out.println(hero.getName() + " encounters "
                + enemy.getName() + "!");

        while (hero.isAlive() && enemy.isAlive()) {

            System.out.println("\n--- Battle Status ---");
            hero.displayStatus();
            enemy.displayStatus();

            System.out.println("\n1. Attack");
            System.out.println("2. Use Health Potion");
            System.out.println("3. Run Away");
            System.out.print("Choose an action: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {

                int heroDamage = hero.attack(enemy);
                logger.logEvent(hero.getName() + " dealt " + heroDamage + " damage to " + enemy.getName() + ".");
                summary.addLine(hero.getName() + " dealt " + heroDamage + " damage to " + enemy.getName() + ".");

                System.out.println("\n" + hero.getName() + " attacks for " + heroDamage + " damage!");

                if (!enemy.isAlive()) {
                    System.out.println(enemy.getName() + " has been defeated!");

                    int reward = enemy.getExperienceReward();
                    hero.gainExperience(reward);

                    System.out.println("You earned " + reward + " experience points!");

                    if (!quest.isCompleted() && !enemy.isAlive()) {

                        quest.complete();

                        System.out.println("\nQUEST COMPLETED: " + quest.getTitle());

                        int questReward = quest.getExperienceReward();
                        hero.gainExperience(questReward);

                        System.out.println("Bonus quest reward: " + questReward + " XP.");
                    }

                    break;

                }

                int enemyDamage = enemy.attack();
                hero.takeDamage(enemyDamage);

                System.out.println(enemy.getName() + " attacks for " + enemyDamage + " damage!");

                if (!hero.isAlive()) {
                    System.out.println("\n" + hero.getName() + " has been defeated!");
                }

            } else if (choice.equals("2")) {

                if (hero.getHealth() == hero.getMaxHealth()) {
                    System.out.println("Your health is already full. Save your potion!");
                    continue;
                }

                Potion potion = hero.getInventory().usePotion();

                if (potion == null) {
                    System.out.println("You have no health potions left!");
                    continue;
                }

                int oldHealth = hero.getHealth();

                hero.heal(potion.getHealingAmount());

                int recoveredHealth = hero.getHealth() - oldHealth;

                System.out.println("\nYou used " + potion.getName() + "!");
                System.out.println("Health recovered: " + recoveredHealth + " HP.");
                System.out.println("Current health: " + hero.getHealth() + "/" + hero.getMaxHealth());

            } else if (choice.equals("3")) {

                System.out.println("You escaped from the battle!");
                break;

            } else {

                System.out.println(
                        "Invalid choice. Please enter 1, 2, or 3.");
            }

        }

        System.out.println("\n========== BATTLE ENDED ==========");
        summary.addLine("Battle ended.");
        logger.logEvent("Battle ended.");

        summary.displaySummary();
    }
}
