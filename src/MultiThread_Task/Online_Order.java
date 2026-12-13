package MultiThread_Task;

class OrderThread extends Thread {
    public void run() {
        System.out.println("Order Processing Started");
        try {
            System.out.println("Order is processing...");
            Thread.sleep(2000);
            System.out.println("Order processing resumed");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Order Completed");
    }
}

public class Online_Order {
    public static void main(String[] args) throws Exception {
        OrderThread t1 = new OrderThread();

        // NEW state
        System.out.println("State: " + t1.getState());

        // Start thread
        t1.start();

        // RUNNABLE state
        System.out.println("State: " + t1.getState());

        // Wait for thread to enter sleep
        Thread.sleep(500);

        // TIMED_WAITING state
        System.out.println("State: " + t1.getState());

        // Wait until thread completes
        t1.join();

        // TERMINATED state
        System.out.println("State: " + t1.getState());
    }
}