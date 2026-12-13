package MultiThread_Task;

class Food {
    boolean foodReady = false;
    synchronized void collectFood() {
        System.out.println("Customer is waiting for food...");
        while (!foodReady) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("Customer received the food!");
    }
    synchronized void prepareFood() {
        System.out.println("Chef is preparing food...");
        foodReady = true;
        System.out.println("Food is ready!");
        notify();
    }
}

public class Food_Order {
    public static void main(String[] args) {
        Food food = new Food();
        Thread customer = new Thread(() -> {
            food.collectFood();
        });

        Thread chef = new Thread(() -> {
            food.prepareFood();
        });

        customer.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        chef.start();
    }
}
