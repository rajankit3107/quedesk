import java.util.ArrayDeque;
import java.util.Queue;

public class Main {
    void main() {
        Queue<String> tickets = new ArrayDeque<>();

        tickets.offer("TKT-001: Login Issue");
        tickets.offer("TKT-002: Payment Failed");
        tickets.offer("TKT-003: Account Blocked");

        System.out.println("Initial Queue: " + tickets);

        resolveTicket(tickets);

        escalateTicket(tickets);
        
        System.out.println("Remaining Tickets: " + tickets);
        
    }

    public static void resolveTicket(Queue<String> tickets) {
        if(tickets.isEmpty()) {
            System.out.println("No Pending Tickets");
            return;
        }
        String ticket = tickets.poll();

        System.out.println("Resolved: " + ticket);
    }

    public static void escalateTicket(Queue<String> tickets) {
        if(tickets.isEmpty()) {
            System.out.println("No tickets to escalate");
            return;
        }

        String ticket = tickets.poll();
        tickets.offer(ticket);

        System.out.println("Moved to Back: " + ticket);

    }
}