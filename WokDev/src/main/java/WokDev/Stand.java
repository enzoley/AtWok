package src.main.java.WokDev;

public class Stand extends Thread{

    public void chief() throws InterruptedException {
        while(true){
            wait();
            System.out.println("Chief is cooking");
            Thread.sleep(400);
            notifyAll();
        }
    }
}
