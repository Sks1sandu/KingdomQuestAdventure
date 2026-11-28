
package kingdomquest;

/**
 *
 * @author MK
 */
public class BattleSummary {
    
    private StringBuilder summary;

    public BattleSummary() {
        summary = new StringBuilder();
    }

    public void addLine(String message) {
        summary.append(message).append("\n");
    }

    public String getSummary() {
        return summary.toString();
    }

    public void displaySummary() {
        System.out.println("\n========== BATTLE SUMMARY ==========");
        System.out.println(summary.toString());
    }
}
