package DemoPrograms;

import java.util.*;

class Passenger {
    int id;
    String name;
    Passenger(int id, String name) {
        this.id = id;
        this.name = name;
    }
    void display() {
        System.out.println(id + " - " + name);
    }
}

public class TicketReservation {

    static int totalSeats = 10;

    static ArrayList<Passenger> confirmed = new ArrayList<>();
    static Queue<Passenger> waiting = new LinkedList<>();

    static void bookTicket(int id, String name) {
        Passenger p = new Passenger(id, name);
        if (confirmed.size() < totalSeats) {
            confirmed.add(p);
            System.out.println("Ticket confirmed For ID: "+id);
        } else {
            waiting.offer(p);
            System.out.println(id+" to waiting list.");
        }
    }

    static void search(int id) {
        for (Passenger p : confirmed) {
            if (p.id == id) {
                System.out.println(id+" found in confirmed list.");
                p.display();
                return;
            }
        }
        for (Passenger p : waiting) {
            if (p.id == id) {
                System.out.println(id+" found in waiting list:");
                p.display();
                return;
            }
        }
        System.out.println("Passenger not found.");
    }

    static void delete(int id) {
        for (Passenger p : confirmed) {
            if (p.id == id) {
                confirmed.remove(p);
                System.out.println("Booking cancelled for ID: "+id);
                if (!waiting.isEmpty()) {
                    confirmed.add(waiting.poll());
                    System.out.println("Seat allotted to next waiting passenger.");
                }
                return;
            }
        }

        Iterator<Passenger> it = waiting.iterator();
        while (it.hasNext()) {
            Passenger p = it.next();
            if (p.id == id) {
                it.remove();
                System.out.println("Removed from waiting list.");
                return;
            }
        }

        System.out.println("Passenger not found.");
    }

    static void displayWaiting() {
        System.out.println("Waiting List:");
        for (Passenger p : waiting) {
            p.display();
        }
    }

    public static void main(String[] args) {

        bookTicket(101, "Rahul");
        bookTicket(102, "Aman");
        bookTicket(103, "Kunal");
        bookTicket(104, "Rohan");
        bookTicket(105, "Arjun");
        bookTicket(106, "Vikram");
        bookTicket(107, "Aditya");
        bookTicket(108, "Sahil");
        bookTicket(109, "Varun");
        bookTicket(110, "Rohit");
        System.out.println("----------------");
        bookTicket(111, "Karthik");
        bookTicket(112, "Nikhil");
        bookTicket(113, "Harsh");
        bookTicket(114, "Dev");
        bookTicket(115, "Manish");
        bookTicket(116, "Ishaan");
        System.out.println("----------------");
        displayWaiting();
        System.out.println("----------------");
        search(103);
        System.out.println("----------------");
        delete(101);
        System.out.println("----------------");
        displayWaiting();
    }
}
