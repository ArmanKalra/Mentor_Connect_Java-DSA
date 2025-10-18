import java.util.ArrayList;
import java.util.List;

public class Mentee extends User {
    private List<String> sessionHistory;

    public Mentee(String name, String email, String password) {
        super(name, email, password);
        this.sessionHistory = new ArrayList<>();
    }

    public void addSession(String sessionDetail) {
        sessionHistory.add(sessionDetail);
    }

    public void viewSessionHistory() {
        System.out.println("---- Session History ----");
        if (sessionHistory.isEmpty()) {
            System.out.println("No sessions booked yet.");
        } else {
            for (int i = 0; i < sessionHistory.size(); i++) {
                System.out.println((i + 1) + ". " + sessionHistory.get(i));
            }
        }
    }
}
