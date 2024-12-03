package dev;


public class Stand{

    private Chef chef = new Chef();

    public Chef getChef() {
        return chef;
    }

    static class Chef extends Thread{
        private Client clientAtStand = null;
        private Boolean isOccupied = false;

        @Override
        public void run() {
            while(true) {
                try {
                    synchronized (isOccupied) {
                        while (clientAtStand == null) {
                            wait();
                        }

                        Thread.sleep(400);
                        System.out.println("Chief is cooking");

                        clientAtStand.notify();
                        clientAtStand = null;
                        this.isOccupied = false;
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        public synchronized void setClientAtStand(Client clientAtStand) {
            this.clientAtStand = clientAtStand;
            this.isOccupied = true;
        }
    }
}
