package SuatXac2;

import java.util.LinkedList;
import java.util.Queue;

public class TicketSystem {
    private Queue<Ticket> ticketQueue = new LinkedList<>();
    private int currentNumber = 0;

    public void issueTicket(String time) {
        currentNumber++;
        Ticket ticket = new Ticket(currentNumber, time);
        ticketQueue.offer(ticket);
        System.out.println("Phát số: " + currentNumber);
    }

    public Ticket callNextTicket() {
        if (ticketQueue.isEmpty()) {
            System.out.println("Không còn số nào!");
            return null;
        }
        return ticketQueue.poll();
    }
}