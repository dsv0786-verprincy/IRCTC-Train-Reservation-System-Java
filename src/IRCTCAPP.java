import java.util.*;

public class IRCTCAPP {
    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        new IRCTCAPP().start();
    }

    public void start() {
        while (true) {
            System.out.println("\n--------- Welcome to IRCTC App ---------");
            if (!userService.isLoggedIn()) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> register();
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("❌ Invalid choice.");
                }
            } else {
                showUserMenu();
            }
        }
    }

    private void register() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        System.out.print("Enter password: ");
        String password = scanner.next();
        scanner.nextLine(); // consume newline
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter contact: ");
        String contact = scanner.next();

        userService.registerUser(username, password, fullName, contact);
    }

    private void login() {
        System.out.print("Enter username: ");
        String username = scanner.next();
        System.out.print("Enter password: ");
        String password = scanner.next();
        userService.loginUser(username, password);
    }

    private void showUserMenu() {
        while (userService.isLoggedIn()) {
            System.out.println("\n--------- User Menu ---------");
            System.out.println("1. Search Train");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. View All Trains");
            System.out.println("6. Logout");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> searchTrain();
                case 2 -> bookTicket();
                case 3 -> viewMyTickets();
                case 4 -> cancelTicket();
                case 5 -> bookingService.listAllTrains();
                case 6 -> userService.logOutUser();
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private void searchTrain() {
        System.out.print("Enter source: ");
        String source = scanner.next();
        System.out.print("Enter destination: ");
        String destination = scanner.next();

        List<Train> trains = bookingService.searchTrain(source, destination);
        if (trains.isEmpty()) {
            System.out.println("❌ No trains found between " + source + " and " + destination);
            return;
        }

        System.out.println("\nTrains found:");
        for (Train train : trains) {
            System.out.println(train);
        }
    }

    private void bookTicket() {
        System.out.print("Enter Train ID: ");
        int trainId = scanner.nextInt();
        System.out.print("Enter number of seats: ");
        int seatCount = scanner.nextInt();

        bookingService.bookTicket(userService.getCurrentUser(), trainId, seatCount);
    }

    private void viewMyTickets() {
        List<Ticket> tickets = bookingService.getTicketsByUser(userService.getCurrentUser());
        if (tickets.isEmpty()) {
            System.out.println("❌ No tickets found.");
            return;
        }
        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }

    private void cancelTicket() {
        System.out.print("Enter Ticket ID to cancel: ");
        int ticketId = scanner.nextInt();
        bookingService.cancelTicket(ticketId, userService.getCurrentUser());
    }

    private void exitApp() {
        System.out.println("🙏 Thank you for using IRCTC App!");
        System.exit(0);
    }
}
