import java.util.Scanner;

class Trip {
    int tripId;
    String from;
    String to;
    double cost;

    Trip(int tripId, String from, String to, double cost) {
        this.tripId = tripId;
        this.from = from;
        this.to = to;
        this.cost = cost;
    }
}

class TripNode {
    Trip info;
    TripNode next;

    TripNode(Trip info) {
        this.info = info;
        this.next = null;
    }
}

class BookingList {
    TripNode start;

    void insertTrip(Trip t) {
        TripNode n = new TripNode(t);

        if (start == null) {
            start = n;
        } else {
            TripNode temp = start;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }
        System.out.println("Trip added");
    }

    void removeLastTrip() {
        if (start == null) {
            System.out.println("No trips available");
            return;
        }

        if (start.next == null) {
            start = null;
            System.out.println("Last trip removed");
            return;
        }

        TripNode temp = start;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
        System.out.println("Last trip removed");
    }

    void showTrips() {
        if (start == null) {
            System.out.println("No trip records");
            return;
        }

        TripNode temp = start;
        while (temp != null) {
            System.out.println("[Trip-" + temp.info.tripId + "] "
                    + temp.info.from + " -> " + temp.info.to
                    + " | Cost: " + temp.info.cost);
            temp = temp.next;
        }
    }

    void findTrip(String place) {
        TripNode temp = start;
        boolean flag = false;

        while (temp != null) {
            if (temp.info.from.equalsIgnoreCase(place) ||
                    temp.info.to.equalsIgnoreCase(place)) {
                System.out.println("Match Found -> Trip ID: " + temp.info.tripId);
                flag = true;
            }
            temp = temp.next;
        }

        if (!flag) {
            System.out.println("No matching trips");
        }
    }

    void flipList() {
        TripNode prev = null, curr = start, next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        start = prev;
        System.out.println("Trip order reversed");
    }

    void showSummary() {
        int count = 0;
        double total = 0;

        TripNode temp = start;

        while (temp != null) {
            count++;
            total += temp.info.cost;
            temp = temp.next;
        }

        System.out.println("Total Trips: " + count);
        System.out.println("Total Earnings: " + total);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingList list = new BookingList();

        int option;

        do {
            System.out.println("\n====== Trip Manager ======");
            System.out.println("1 -> New Booking");
            System.out.println("2 -> Cancel Recent Trip");
            System.out.println("3 -> Show All Trips");
            System.out.println("4 -> Search by Location");
            System.out.println("5 -> Reverse Order");
            System.out.println("6 -> View Summary");
            System.out.println("0 -> Exit");
            System.out.print("Choose option: ");

            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Trip ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("From: ");
                    String from = sc.nextLine();

                    System.out.print("To: ");
                    String to = sc.nextLine();

                    System.out.print("Cost: ");
                    double cost = sc.nextDouble();

                    list.insertTrip(new Trip(id, from, to, cost));
                    break;

                case 2:
                    list.removeLastTrip();
                    break;

                case 3:
                    list.showTrips();
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter location: ");
                    String loc = sc.nextLine();
                    list.findTrip(loc);
                    break;

                case 5:
                    list.flipList();
                    break;

                case 6:
                    list.showSummary();
                    break;

                case 0:
                    System.out.println("Program closed");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (option != 0);

        sc.close();
    }
}