package kingdomquest;

/**
 *
 * @author MK
 */
public class GameEventTracker implements Runnable {

    private int eventsRecorded = 0;

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            recordEvent("Game event " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Event tracking was interrupted.");
                return;
            }
        }
    }

    public synchronized void recordEvent(String event) {
        eventsRecorded++;

        System.out.println(
                event + " recorded. Total events: " + eventsRecorded
        );
    }

    public synchronized int getEventsRecorded() {
        return eventsRecorded;
    }
}
