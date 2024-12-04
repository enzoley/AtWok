package dev;


/**
 * Implements the chief behavior. Here, chief and stand are merged as a unique class.
 */
public class Stand{
    /**
     * Says if the chief available to cook the food of a new client.
     */
    private boolean chiefAvailable = true;

    /**
     * Details the chief behavior:
     * - Wait a client to come.
     * - Cook his food.
     * - Notify him when finished.
     * @param client Used only for printing information.
     * @throws InterruptedException if any thread interrupted the current thread before or while the current thread was waiting.
     */
    public synchronized void goToChief(Client client) throws InterruptedException {
        while (!chiefAvailable) {
            wait();
        }
        chiefAvailable = false;
        System.out.println("Chief : IS COOKING for client " + client.index);
        Thread.sleep(400);
        System.out.println("Chief : ENDS COOKING for client " + client.index);
        chiefAvailable = true;
        notifyAll();
    }
}
