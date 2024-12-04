package dev;

import java.util.Random;


/**
 * Class that implements client behavior.
 */
public class Client extends Thread{

    /**
     * Reference to the restaurant in which the client will eat.
     */
    private final Restaurant restaurant;

    /**
     * Client id.
     */
    public final int index;

    /**
     * Client constructor
     * @param restaurant Reference to the restaurant in which the client will eat.
     * @param i Client id.
     */
    public Client(Restaurant restaurant, int i) {
        this.restaurant = restaurant;
        this.index = i;
    }

    /**
     * Implements the client behavior:
     *  - Come into the restaurant and sit at a table.
     *  - Get foods from the buffet.
     *  - Go to the stand to make your food cooked by the chief.
     *  - Eat.
     *  - Go out to the restaurant.
     */
    @Override
    public void run() {
        try {
            sitOnTable();
            chooseFood();
            goToStand();
            eat();
            goOut();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("A thread error occurs when running.");
        }
    }

    /**
     * Client sit at a table of the restaurant.
     * @throws InterruptedException if the current thread is interrupted
     */
    private void sitOnTable() throws InterruptedException {
        restaurant.takeASeat();
        System.out.println("Client "+ index +": ENTER into Restaurant.");
    }

    /**
     * Client goes to the buffet to choose his food.
     * @throws InterruptedException if takeFood method from Buffet throws InterruptedException.
     */
    private void chooseFood() throws InterruptedException {
        System.out.println("Client "+ index +": CHOOSING its food.");
        restaurant.getBuffet().takeFood();
    }

    /**
     * Client goes to the stand to make his food cooked by the chief.
     * @throws InterruptedException if any thread interrupted the current thread before or while the current thread was waiting.
     */
    private void goToStand() throws InterruptedException {
        System.out.println("Client "+ index +": WAITING for Chief");
        restaurant.getStand().goToChief(this);
    }

    /**
     * Clients eats his food at the table (between 200 and 300 ms).
     * @throws InterruptedException if any thread has interrupted the current thread.
     */
    private void eat() throws InterruptedException {
        System.out.println("Client "+ index +": EATING");
        Random random = new Random();
        Thread.sleep((random.nextInt(100)+200));
    }

    /**
     * The client goes out from the restaurant.
     */
    private void goOut() {
        restaurant.leaveTheSeat();
        System.out.println("Client "+ index +": GOES OUT");
    }
}
