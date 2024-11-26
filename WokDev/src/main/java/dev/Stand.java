package src.main.java.dev;

public class Stand{

    public void chief() throws InterruptedException {
        while(true){
            wait();
            System.out.println("Chief is cooking");
            Thread.sleep(400);
            notifyAll();
        }
    }
}
