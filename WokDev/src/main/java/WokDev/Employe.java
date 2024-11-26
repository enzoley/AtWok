package src.main.java.WokDev;

import src.main.java.WokDev.Buffet.Component;

public class Employe extends Thread{
    Buffet buffet;

    public Employe(Buffet buffet) {
        this.buffet = buffet;
    }

    @Override
    public void run(){
        while(true){
            work();
        }
    }

    public void work() {
        Component[] components = this.buffet.getComponents();
        for(Component component : components) {
            int amount = component.getAmount();
            if(amount < 100) {
                component.addFood(1000-amount);
                System.out.println("Employe added " + (1000-amount) + " of " + component.getName());
            }
        }
    }
}
