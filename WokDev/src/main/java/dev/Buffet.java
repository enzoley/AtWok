package dev;

import java.util.Random;

/**
 * Implements the buffet and plates it is composed of.
 */
public class Buffet {

    /**
     * Table of components.
     */
    private final Component[] components;

    /**
     * Buffet constructor
     */
    public Buffet() {
        components = new Component[4];
        components[0] = new Component("Fish", 1000);
        components[1] = new Component("Meat", 1000);
        components[2] = new Component("Vegetables", 1000);
        components[3] = new Component("Noddles", 1000);
    }

    /**
     * Components table getter
     * @return the table of components
     */
    public Component[] getComponents() {
        return components;
    }

    /**
     * Client take food from the different components of the Buffet.
     * @throws InterruptedException if takeFood method from component throws InterruptedException.
     */
    public void takeFood() throws InterruptedException {
        Random random = new Random();
        for(Component component : components) {
            int amount = random.nextInt(100);
            component.takeFood(amount);
        }
    }


    /**
     * Inner class that implements the component
     */
    public static class Component {
        /**
         * Name of the component
         */
        private final String name;

        /**
         * Food weight of the component (in grams)
         */
        private int amount;

        /**
         * Component constructor
         * @param name name of the component
         * @param amount Food weight of the component (in grams)
         */
        public Component(String name, int amount) {
            this.name = name;
            this.amount = amount;
        }

        /**
         * Food weight getter
         * @return Food weight of the component (in grams)
         */
        public int getAmount() {
            return this.amount;
        }


        /**
         * Synchronized method to take food from the component.
         * @param amount food weight to take (in grams)
         * @throws InterruptedException if any thread interrupted the current thread before or while the current thread was waiting.
         */
        public synchronized void takeFood(int amount) throws InterruptedException {
                while(this.amount < amount) {
                    wait();
                }
                this.amount -= amount;
                System.out.println("Buffet : " + amount + " of " + this.name + " taken. REMAINING: " + this.amount + " g");
        }

        /**
         * Synchronized method to add food weight to the component.
         * @param amount food weight to add (in grams)
         */
        public synchronized void addFood(int amount) {
            synchronized (this) {
                this.amount += amount;
                System.out.println("Buffet: " + amount + " of " + this.name + " add. REMAINING: " + this.amount + " g");
                notifyAll();
            }
        }
    }
}
