package src.main.java.WokDev;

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

        public void takeFood(int amount) {
            System.out.println("Taking " + amount + " of " + this.name + ". Remaining: " + this.amount + " g");
            this.amount -= amount;
        }

        public void addFood(int amount) {
            System.out.println("Putting " + amount + " of " + this.name + ". Remaining: " + this.amount + " g");
            this.amount += amount;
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

    public void takeFood(int index, int amount) {
        components[index].takeFood(amount);
    }

    public void addFood(int index, int amount) {
        components[index].addFood(amount);
    }

    public void takeFood(){
        Random random = new Random();
        for(Component component : components) {
            int amount = random.nextInt(100);
            component.takeFood(amount);
        }
    }

}
