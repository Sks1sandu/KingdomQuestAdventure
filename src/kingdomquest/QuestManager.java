
package kingdomquest;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author MK
 */
public class QuestManager implements java.io.Serializable{
    
    private static final long serialVersionUID = 1L;
     private List<Quest> quests;

    public QuestManager() {
        quests = new ArrayList<>();
    }

    public void addQuest(Quest quest) {
        quests.add(quest);
        System.out.println("Quest added: " + quest.getTitle());
    }

    public void displayQuests() {

        System.out.println("\n========== QUEST JOURNAL ==========");

        if (quests.isEmpty()) {
            System.out.println("No quests available.");
            return;
        }

        for (Quest quest : quests) {
            quest.displayQuest();
            System.out.println("------------------------------");
        }
    }

    public Quest findQuest(String title) {

        for (Quest quest : quests) {
            if (quest.getTitle().equalsIgnoreCase(title)) {
                return quest;
            }
        }

        return null;
    }

    public int getCompletedQuestCount() {

        int count = 0;

        for (Quest quest : quests) {
            if (quest.isCompleted()) {
                count++;
            }
        }

        return count;
    }
    
}
