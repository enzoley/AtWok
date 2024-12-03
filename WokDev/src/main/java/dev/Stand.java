package dev;


public class Stand{

    private Chef chef;

    class Chef extends Thread{
        public void chief(Client client) throws InterruptedException {
            while(true){
                System.out.println("Chief is cooking");
                Thread.sleep(400);
                client.notify();
            }
        }
    }


}
