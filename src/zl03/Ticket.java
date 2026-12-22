package zl03;

public class Ticket {
    private final int number;
    private final String event;
    private final int price;
    static private int totalTicketsCreated = 0;

    public Ticket(String event, int price) {
        totalTicketsCreated++;
        this.number = totalTicketsCreated;
        this.event = event;
        this.price = price;
    }
    public Ticket(String event) {
        this(event , 50);
    }
    public Ticket(Ticket other) {
        this(other.event, other.price);


    }
    public int getNumber() {
        return number;
    }
    public String getEvent() {
        return event;
    }
    public int getPrice() {
        return price;
    }
    public static  int getCreatedCount() {
        return totalTicketsCreated;
    }
    public String getInfo(){
        return "Bilet #" + number + ": " + event + ", " + price + " zł";
    }

}