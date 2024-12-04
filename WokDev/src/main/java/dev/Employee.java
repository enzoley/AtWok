package dev;

/**
 * Implements the Employe behavior.
 */
public class Employee extends Thread{
    /**
     * Reference to the buffet of the restaurant.
     */
    private final Buffet buffet;

    /**
     * Employee constructor.
     * @param buffet Reference to the buffet of the restaurant.
     */
    public Employee(Buffet buffet) {
        this.buffet = buffet;
        this.setDaemon(true);
    }

    /**
     * Simulate the Employee behavior: if a dish has too little food, refill it.
     */
    @Override
    public void run(){
        while(true){
            Buffet.Component[] components = this.buffet.getComponents();
            for(Buffet.Component component : components) {
                int amount = component.getAmount();
                if(amount < 100) {
                    component.addFood(1000-amount);
                }
            }
        }
    }
}
