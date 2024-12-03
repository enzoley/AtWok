package dev;

import java.util.Random;

public class Buffet {

    public class Component {
        private String name;
        private int amount;

        public Component(String name, int amount) {
            this.name = name;
            this.amount = amount;
        }

        public int getAmount() {
            return this.amount;
        }

        public String getName() {
            return this.name;
        }

        public synchronized void takeFood(int amount) {
                this.amount -= amount;
                System.out.println("Taking " + amount + " of " + this.name + ". Remaining: " + this.amount + " g");
        }

        public synchronized void addFood(int amount) {
            synchronized (this) {
                this.amount += amount;
                System.out.println("Putting " + amount + " of " + this.name + ". Remaining: " + this.amount + " g");
                notifyAll();
            }
        }
    }

    private Component[] components;

    public Buffet() {
        components = new Component[4];
        components[0] = new Component("Fish", 1000);
        components[1] = new Component("Meat", 1000);
        components[2] = new Component("Vegetables", 1000);
        components[3] = new Component("Noddles", 1000);
    }

    public Component[] getComponents() {
        return components;
    }

    public void takeFood(Client client) throws InterruptedException {
        Random random = new Random();
        for(Component component : components) {
            int amount = random.nextInt(100);
            synchronized(component) {
                while(component.getAmount() - amount < 0) {
                    component.wait();
                }
            }
            component.takeFood(amount);
        }
    }

}
