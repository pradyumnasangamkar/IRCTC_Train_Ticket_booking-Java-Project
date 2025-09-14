import java.util.*;

public class BookingService {
    private List<Train> trains = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();

    public BookingService() {
        // Pre-loaded trains
        trains.add(new Train(101, "Rajdhani Express", "Delhi", "Mumbai", 50));
        trains.add(new Train(102, "Shatabdi Express", "Delhi", "Lucknow", 40));
        trains.add(new Train(103, "Duronto Express", "Mumbai", "Kolkata", 60));
        trains.add(new Train(104, "Intercity Express", "Chennai", "Bangalore", 45));
        trains.add(new Train(105, "Garib Rath", "Hyderabad", "Delhi", 70));
    }

    public List<Train> searchTrain(String source, String destination) {
        List<Train> result = new ArrayList<>();
        for (Train train : trains) {
            if (train.getSource().equalsIgnoreCase(source) &&
                    train.getDestination().equalsIgnoreCase(destination)) {
                result.add(train);
            }
        }
        return result;
    }

    public void listAllTrains() {
        System.out.println("\nAvailable Trains:");
        for (Train train : trains) {
            System.out.println(train);
        }
    }

    public Ticket bookTicket(User user, int trainId, int seats) {
        for (Train train : trains) {
            if (train.getTrainId() == trainId && train.getSeatsAvailable() >= seats) {
                train.bookSeats(seats);
                Ticket ticket = new Ticket(user, train, seats);
                tickets.add(ticket);
                return ticket;
            }
        }
        System.out.println("Booking failed. Train not found or insufficient seats.");
        return null;
    }

    public List<Ticket> getTicketsByUser(User user) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getUser().equals(user)) {
                result.add(ticket);
            }
        }
        return result;
    }

    public void cancelTicket(int ticketId, User user) {
        Iterator<Ticket> iterator = tickets.iterator();
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if (ticket.getTicketId() == ticketId && ticket.getUser().equals(user)) {
                ticket.getTrain().cancelSeats(ticket.getSeats());
                iterator.remove();
                System.out.println("Ticket cancelled successfully.");
                return;
            }
        }
        System.out.println("No such ticket found for cancellation.");
    }
}
