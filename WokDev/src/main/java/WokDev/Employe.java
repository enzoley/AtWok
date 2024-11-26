package src.main.java.WokDev;

import src.main.java.WokDev.Buffet.Component;

public class Employe {
    Buffet buffet;

    public Employe(Buffet buffet) {
        this.buffet = buffet;
    }

    public void work() {
        Component[] components = this.buffet.getComponents();
    }
}
