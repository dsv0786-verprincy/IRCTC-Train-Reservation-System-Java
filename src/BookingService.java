import java.util.*;

public class BookingService {
    private List<Train> trainList = new ArrayList<>();
    private List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {
        trainList.add(new Train(101, "Rajdhani Express", "Delhi", "Nagpur", 100));
        trainList.add(new Train(102, "Vande Bharat", "Delhi", "Kanpur", 120));
        trainList.add(new Train(103, "Duronto Express", "Kanpur", "Varanasi", 150));
        trainList.add(new Train(104, "Shatabdi Express", "Ahmedabad", "Nagpur", 80));
        trainList.add(new Train(105, "Tejas Express", "Mumbai", "Indore", 90));
    }

    public List<Train> searchTrain(String source, String destination) {
        List<Train> res = new ArrayList<>();
        for (Train train : trainList) {
            if (train.getSource().equalsIgnoreCase(source)
                    && train.getDestination().equalsIgnoreCase(destination)) {
                res.add(train);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user, int trainId, int seatCount) {
        for (Train train : trainList) {
            if (train.getTrainId() == trainId) {
                if (train.bookSeats(seatCount)) {
                    Ticket ticket = new Ticket(user, train, seatCount);
                    ticketList.add(ticket);
                    System.out.println("✅ Ticket booked successfully!");
                    return ticket;
                } else {
                    System.out.println("❌ Not enough seats available.");
                    return null;
                }
            }
        }
        System.out.println("❌ Train ID not found.");
        return null;
    }

    public List<Ticket> getTicketsByUser(User user) {
        List<Ticket> res = new ArrayList<>();
        for (Ticket ticket : ticketList) {
            if (ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                res.add(ticket);
            }
        }
        return res;
    }

    public boolean cancelTicket(int ticketId, User user) {
        Iterator<Ticket> iterator = ticketList.iterator();
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if (ticket.getTicketId() == ticketId &&
                    ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                Train train = ticket.getTrain();
                train.cancelSeats(ticket.getSeatBooked());
                iterator.remove();
                System.out.println("✅ Ticket " + ticketId + " cancelled successfully.");
                return true;
            }
        }
        System.out.println("❌ Ticket not found or does not belong to you.");
        return false;
    }

    public void listAllTrains() {
        System.out.println("\n--- List of All Trains ---");
        for (Train train : trainList) {
            System.out.println(train);
        }
    }
}
