package zl03;

public class TicketApp {
    public static void main(String[] args) {
        Ticket[] tickets = {new Ticket("Koncert", 100),
                new Ticket("Kino"),
                new Ticket("Muzeum", 70)

        };
        Ticket copy = new Ticket(tickets[2]);
        for (Ticket ticket : tickets) {
            System.out.println(ticket.getInfo());
        }
        System.out.println(copy.getInfo());

        System.out.println("Liczba wszystkich biletów: " + Ticket.getCreatedCount());
    }
}
