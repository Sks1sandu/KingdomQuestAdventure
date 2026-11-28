
package kingdomquest;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author MK
 */
public class GameSaveManager {
    
  private static final String SAVE_FILE = "hero_save.dat";

    public void saveGame(Hero hero, QuestManager questManager)
            throws IOException {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                        new FileOutputStream(SAVE_FILE))) {

            output.writeObject(hero);
            output.writeObject(questManager);

            System.out.println("Game saved successfully!");
        }
    }

    public Object[] loadGame()
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
                new ObjectInputStream(
                        new FileInputStream(SAVE_FILE))) {

            Hero hero = (Hero) input.readObject();
            QuestManager questManager =
                    (QuestManager) input.readObject();

            System.out.println("Game loaded successfully!");

            return new Object[]{hero, questManager};
        }
    }
}
