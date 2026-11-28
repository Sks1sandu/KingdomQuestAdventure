package kingdomquest;

/**
 *
 * @author MK
 */
public class Quest implements java.io.Serializable{
    
    private static final long serialVersionUID = 1L;

    private String title;
    private String description;
    private int experienceReward;
    private QuestStatus status;

    public Quest(String title, String description,
            int experienceReward) {

        this.title = title;
        this.description = description;
        this.experienceReward = experienceReward;
        this.status = QuestStatus.NOT_STARTED;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getExperienceReward() {
        return experienceReward;
    }

    public boolean isCompleted() {
        return status == QuestStatus.COMPLETED;
    }

    public void start() {
        if (status == QuestStatus.NOT_STARTED) {
            status = QuestStatus.IN_PROGRESS;
        }
    }

    public void complete() {
        status = QuestStatus.COMPLETED;
    }

    public QuestStatus getStatus() {
        return status;
    }

    public void displayQuest() {
        System.out.println("Quest: " + title);
        System.out.println("Description: " + description);
        System.out.println("Experience Reward: " + experienceReward);
        System.out.println("Status: " + status);
    }

    @Override
    public String toString() {
        return title + " - " + status;
    }
}
