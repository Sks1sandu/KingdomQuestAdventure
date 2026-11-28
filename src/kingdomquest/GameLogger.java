package kingdomquest;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author MK
 */
public class GameLogger {

    private static final String FILE_NAME = "game_log.txt";

    public void logEvent(String message) {
        try (BufferedWriter writer
                = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            writer.write(message);
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Could not write to game log: "
                    + e.getMessage());
        }
    }
    
    public void displayLogs() {
    try (BufferedReader reader
            = new BufferedReader(new FileReader(FILE_NAME))) {

        String line;

        System.out.println("\n========== GAME LOG ==========");

        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }

    } catch (IOException e) {
        System.out.println("Could not read game log: "
                + e.getMessage());
    }
}
}
