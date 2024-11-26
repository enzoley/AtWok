package src.main.java.WokDev;

public class Restaurant {
    private static final int MAX_PLACES = 25;

    private int nbPlaces;
    private final Buffet buffet;
    private final Stand stand;

    public Restaurant(){
        this.nbPlaces = MAX_PLACES;
        this.buffet = new Buffet();
        this.stand = new Stand();
    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}