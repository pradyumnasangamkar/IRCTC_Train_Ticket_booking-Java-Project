public class Ticket {
    private static int counter = 1;
    private int ticketId;
    private User user;
    private Train train;
    private int seats;

    public Ticket(User user, Train train, int seats) {
        this.ticketId = counter++;
        this.user = user;
        this.train = train;
        this.seats = seats;
    }

    public int getTicketId() { return ticketId; }
    public User getUser() { return user; }
    public Train getTrain() { return train; }
    public int getSeats() { return seats; }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", user=" + user.getFullName() +
                ", train=" + train.getName() +
                ", seats=" + seats +
                '}';
    }
}
