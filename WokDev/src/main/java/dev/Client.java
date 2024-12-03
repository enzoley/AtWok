package dev;

import java.util.Random;
import java.util.concurrent.Semaphore;
import java.util.logging.Logger;

public class Client extends Thread{

    private static final Logger log = Logger.getLogger(Client.class.getName());
    private final Restaurant restaurant;
    private final int index;

    public Client(Restaurant restaurant, int i) {
        this.restaurant = restaurant;
        this.index = i;
    }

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


    private void sitOnTable() throws InterruptedException {
        restaurant.placeClient();
        log.info("Client "+ index +": ENTER into Restaurant.");
    }

    private void chooseFood() throws InterruptedException {
        log.info("Client "+ index +": CHOOSING its food.");
        restaurant.getBuffet().takeFood(this);
    }

    private void goToStand() throws InterruptedException {
        log.info("Client "+ index +": WAITING for Chief.");
        restaurant.getStand().getChef().setClientAtStand(this);
    }

    private void eat() throws InterruptedException {
        log.info("Client "+ index +": EATING.");
        Random random = new Random();
        Thread.sleep((random.nextInt(100)+200));
    }

    private void goOut() throws InterruptedException {
        restaurant.freePlace();
        log.info("Client "+ index +": GOES OUT");
    }
}
