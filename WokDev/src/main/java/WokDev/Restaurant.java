package src.main.java.WokDev;

import java.util.concurrent.Semaphore;
import java.util.logging.Logger;

public class Restaurant{
    private static final Logger log = Logger.getLogger(Restaurant.class.getName());

    private static final int MAX_PLACES = 25;
    private final Semaphore clientPlace = new Semaphore(MAX_PLACES);

    private final Buffet buffet;
    private final Stand stand;
    private final Employe employe;

    public Restaurant(){
        this.buffet = new Buffet();
        this.stand = new Stand();
        this.employe = new Employe(this.buffet);
        this.employe.start();
    }

    public void placeClient() throws InterruptedException {
        clientPlace.acquire();
    }

    public void freePlace() {
        clientPlace.release();
    }

    Buffet getBuffet(){
        return buffet;
    }

    Stand getStand(){
        return stand;
    }

    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant();

        for (int i = 0; i < 50; i++) {
            Client client = new Client(restaurant, i);
            client.start();
        }
    }
}