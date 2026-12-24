import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    void main() {
        Queue<String> tickets = new ArrayDeque<>();

        tickets.offer("TKT-001: Login Issue");
        tickets.offer("TKT-002: Payment Failed");
        tickets.offer("TKT-003: Account Blocked");

        for(int i = 0 ; i < tickets.size() ; i++) {
            System.out.println("Pending Tickets: " + tickets);

            System.out.println("Resolving: " + tickets.poll());
    
            System.out.println("Remaining Tickets: " + tickets);
        }
    }
}