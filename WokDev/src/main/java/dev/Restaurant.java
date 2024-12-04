package dev;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

/**
 * Implements the Restaurant.
 */
public class Restaurant{
    /**
     * Number of client that are waiting for a seat.
     */
    private static final int NB_CLIENTS = 2000;

    /**
     * Number of places in the restaurant.
     */
    private static final int MAX_PLACES = 25;

    /**
     * Semaphore used to enter and sit at a table into the restaurant.
     */
    private static final Semaphore seat = new Semaphore(MAX_PLACES);

    /**
     * Reference to the buffet of the restaurant.
     */
    private final Buffet buffet;

    /**
     * Reference to the cooking stand where the chief is waiting for client.
     */
    private final Stand stand;

    /**
     * Restaurant constructor.
     */
    public Restaurant(){
        this.buffet = new Buffet();
        this.stand = new Stand();
        Employee employee = new Employee(this.buffet);
        employee.start();
    }

    /**
     * When a client sits on a table.
     * @throws InterruptedException if the current thread is interrupted
     */
    public void takeASeat() throws InterruptedException {
        seat.acquire();
    }

    /**
     * When a client ended his launch and leaves the table.
     */
    public void leaveTheSeat() {
        seat.release();
    }

    /**
     * Buffet getter.
     * @return Reference to the buffet of the restaurant.
     */
    Buffet getBuffet(){
        return buffet;
    }

    /**
     * Cooking stand getter.
     * @return Reference to the cooking stand of the restaurant.
     */
    Stand getStand(){
        return stand;
    }

    /**
     * Main methods that instanciates the restaurant and starts the simulation.
     * @param args None.
     * @throws InterruptedException if any thread has interrupted the current thread.
     */
    public static void main(String[] args) throws InterruptedException {
        List<Client> clients = new ArrayList<>();

        Restaurant restaurant = new Restaurant();

        long beginning = System.currentTimeMillis();
        for (int i = 0; i < Restaurant.NB_CLIENTS; i++) {
            Client client = new Client(restaurant, i);
            client.start();
            clients.add(client);
        }

        for (Client client : clients) {
            client.join();
        }
        long end = System.currentTimeMillis();
        long diff = end - beginning;
        long min = diff/60000;
        long sec = (diff-min*60000)/1000;

        System.out.println("\n-------------------------------------------------------");
        System.out.println("SERVICE ENDS IN "+min+" min "+sec+" s "+(diff-min*60000-sec*1000)+" ms.");
        System.out.println("-------------------------------------------------------\n");
    }
}