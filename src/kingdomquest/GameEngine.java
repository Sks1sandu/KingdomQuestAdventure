package kingdomquest;

import static java.lang.System.out;
import java.util.Scanner;

/**
 *
 * @author MK
 */
public class GameEngine {

    private Scanner scanner = new Scanner(System.in);
    private Hero currentHero;
    private QuestManager questManager;
    private EnemyTracker enemyTracker = new EnemyTracker();
    private EnemyStatistics enemyStatistics = new EnemyStatistics();
    private EnemyQueue enemyQueue = new EnemyQueue();
    private GameSaveManager saveManager = new GameSaveManager();
    private Leaderboard leaderboard = new Leaderboard();

    public void startGame() {

        boolean running = true;

        while (running) {

            System.out.println("\n========================================");
            System.out.println("       KINGDOM QUEST ADVENTURE");
            System.out.println("========================================");
            System.out.println("1. Start New Game");
            System.out.println("2. Load Saved Game");
            System.out.println("3. View Leaderboard");
            System.out.println("4. View Hero Status");
            System.out.println("5. View Inventory");
            System.out.println("6. View Quest Journal");
            System.out.println("7. Save Game");
            System.out.println("8. Exit");
            System.out.println("9. Choose / Start Quest");
            System.out.println("10. View Game Log");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    startNewGame();
                    break;

                case "2":
                    try {
                        Object[] savedGame = saveManager.loadGame();

                        currentHero = (Hero) savedGame[0];
                        questManager = (QuestManager) savedGame[1];
                        leaderboard.addHero(currentHero);

                        System.out.println("Welcome back, " + currentHero.getName() + "!");

                    } catch (java.io.IOException | ClassNotFoundException e) {
                        System.out.println("Could not load saved game: " + e.getMessage());
                    }
                    break;

                case "3":
                    leaderboard.displayLeaderboard();
                    break;

                case "4":
                    if (currentHero == null) {
                        System.out.println("Start a new game or load a saved game first.");
                    } else {
                        currentHero.displayStatus();
                        System.out.println("Attack Damage: " + currentHero.attack());
                    }
                    break;

                case "5":
                    if (currentHero == null) {
                        System.out.println("Start a new game or load a saved game first.");
                    } else {
                        currentHero.getInventory().displayInventory();
                    }
                    break;

                case "6":
                    if (questManager == null) {
                        System.out.println("Start a new game or load a saved game first.");
                    } else {
                        questManager.displayQuests();
                    }
                    break;

                case "7":
                    if (currentHero != null && questManager != null) {
                        try {
                            saveManager.saveGame(currentHero, questManager);
                        } catch (java.io.IOException e) {
                            System.out.println("Could not save game: "
                                    + e.getMessage());
                        }
                    } else {
                        System.out.println(
                                "Start a new game or load a saved game first.");
                    }
                    break;

                case "8":
                    if (currentHero != null && questManager != null) {
                        try {
                            saveManager.saveGame(currentHero, questManager);
                            System.out.println("Your game progress has been saved.");
                        } catch (java.io.IOException e) {
                            System.out.println("Could not save game: " + e.getMessage());
                        }
                    }

                    System.out.println("Thank you for playing Kingdom Quest Adventure!");
                    return;

                case "9":
                    startQuest();
                    break;

                case "10":
                    GameLogger logger = new GameLogger();
                    logger.displayLogs();
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 10.");
                    break;
            }
        }
    }

    private void startNewGame() {

        if (currentHero != null && questManager != null) {
            System.out.println(
                    "A game is already active. Save or load your game first.");
            return;
        }

        System.out.println("\n========== NEW ADVENTURE ==========");

        System.out.print("Enter your hero's name: ");
        String name = scanner.nextLine().trim();

        try {
            validateHeroName(name);
        } catch (InvalidHeroException e) {
            System.out.println("Invalid hero: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\nChoose your hero:");
            System.out.println("1. Warrior");
            System.out.println("2. Archer");
            System.out.println("3. Wizard");
            System.out.print("Enter your choice: ");

            String heroChoice = scanner.nextLine();

            switch (heroChoice) {
                case "1":
                    currentHero = new Warrior(name);
                    break;

                case "2":
                    currentHero = new Archer(name);
                    break;

                case "3":
                    currentHero = new Wizard(name);
                    break;

                default:
                    System.out.println(
                            "Invalid hero choice. Please enter 1, 2, or 3.");
                    continue;
            }

            break;
        }

        leaderboard.addHero(currentHero);

        Weapon startingWeapon = new Weapon("Steel Sword", 10);

        currentHero.addWeaponToInventory(startingWeapon);
        currentHero.equipWeapon(startingWeapon);  

        Hero.SpecialAbility ability = currentHero.new SpecialAbility("Power Strike", 20);

        ability.displayAbility();

        currentHero.getInventory().addPotion(new Potion("Small Health Potion", 30));
        currentHero.getInventory().addPotion(new Potion("Small Health Potion", 30));
        currentHero.getInventory().displayInventory();

        System.out.println("\nHero created successfully!");
        System.out.println("Welcome to the kingdom, " + currentHero.getName() + "!");

        System.out.println("\n========== HERO STATUS ==========");
        currentHero.displayStatus();

        out.println("\nYour adventure is ready to begin!");

        questManager = new QuestManager();

        Quest quest = new Quest(
                "Defeat the Goblin",
                "Defeat the Goblin threatening the kingdom.",
                100
        );

        questManager.addQuest(quest);
        Quest forestQuest = new Quest(
                "Clear the Forest",
                "Defeat the dangerous wolf guarding the forest.",
                150
        );

        questManager.addQuest(forestQuest);

        Quest treasureQuest = new Quest(
                "Recover the Lost Treasure",
                "Defeat the guardian protecting the lost treasure.",
                200
        );

        questManager.addQuest(treasureQuest);

        System.out.println("\n========== NEW QUEST ==========");
        questManager.displayQuests();

        System.out.println("\n========== MANA EXCEPTION TEST ==========");

        try {
            currentHero.useMana(currentHero.getMana() + 10);

        } catch (InsufficientManaException e) {
            System.out.println("Mana error handled: " + e.getMessage());

        } finally {
            System.out.println("Mana check completed.");
        }
        System.out.println("Experience as Integer object: "
                + currentHero.getExperienceAsObject());

        System.out.println("Experience as primitive int: "
                + currentHero.getExperienceAsPrimitive());

        int parsedExperience = Integer.parseInt(
                String.valueOf(currentHero.getExperience())
        );

        System.out.println("Parsed experience: " + parsedExperience);

        Integer boxedExperience = currentHero.getExperience();
        int unboxedExperience = boxedExperience;

        System.out.println("Autoboxed experience: " + boxedExperience);
        System.out.println("Unboxed experience: " + unboxedExperience);

        class HeroReport {

            public void display(Hero hero) {
                System.out.println("\n========== HERO REPORT ==========");
                System.out.println("Name: " + hero.getName());
                System.out.println("Type: " + hero.getHeroType());
                System.out.println("Level: " + hero.getLevel());
                System.out.println("Experience: " + hero.getExperience());
            }
        }

        HeroReport report = new HeroReport();
        report.display(currentHero);

        Runnable announcement = new Runnable() {
            @Override
            public void run() {
                System.out.println("\nA new adventure awaits "
                        + currentHero.getName() + "!");
            }
        };

        announcement.run();
        GameEngine.GameInfo.displayInfo();

        GameEventTracker eventTracker = new GameEventTracker();

        Thread thread1 = new Thread(eventTracker);
        Thread thread2 = new Thread(eventTracker);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }

        System.out.println(
                "Total events recorded: " + eventTracker.getEventsRecorded()
        );
    }

    private void validateHeroName(String name)
            throws InvalidHeroException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidHeroException(
                    "Hero name cannot be empty.");
        }

        if (!name.matches(".*[a-zA-Z].*")) {
            throw new InvalidHeroException(
                    "Hero name must contain at least one letter.");
        }
    }

    public static class GameInfo {

        public static void displayInfo() {
            System.out.println("\n========== GAME INFORMATION ==========");
            System.out.println("Game: Kingdom Quest Adventure");
            System.out.println("Genre: Fantasy Adventure");
            System.out.println("Objective: Complete quests and defeat enemies.");
        }
    }

    private void startQuest() {
        if (currentHero == null || questManager == null) {
            System.out.println("Start a new game or load a saved game first.");
            return;
        }

        questManager.displayQuests();

        System.out.print("Enter quest title: ");
        String questTitle = scanner.nextLine().trim();

        Quest quest = questManager.findQuest(questTitle);

        if (quest == null) {
            System.out.println("Quest not found. Please try again.");
            return;
        }

        if (quest.isCompleted()) {
            System.out.println("You have already completed this quest!");
            return;
        }

        System.out.println("Selected quest: " + quest.getTitle());

        Enemy enemy;

        switch (quest.getTitle()) {
            case "Defeat the Goblin":
                enemy = new Enemy("Goblin", 60, 10, 50);
                break;

            case "Clear the Forest":
                enemy = new Enemy("Forest Wolf", 80, 12, 75);
                break;

            case "Recover the Lost Treasure":
                enemy = new Enemy("Treasure Guardian", 100, 15, 100);
                break;

            default:
                System.out.println("No enemy is configured for this quest.");
                return;
        }

        enemyQueue.addEnemy(enemy);
        enemyQueue.displayQueue();

        Enemy nextEnemy = enemyQueue.getNextEnemy();

        if (nextEnemy != null) {
            Battle battle = new Battle();
            battle.startBattle(currentHero, nextEnemy, quest);

            if (!nextEnemy.isAlive()) {
                enemyTracker.addDefeatedEnemy(nextEnemy.getName());
                enemyStatistics.recordDefeat(nextEnemy.getName());
            }

            questManager.displayQuests();
            System.out.println("Completed Quests: "
                    + questManager.getCompletedQuestCount());

            enemyTracker.displayDefeatedEnemies();
            enemyStatistics.displayStatistics();
        }
    }

}
