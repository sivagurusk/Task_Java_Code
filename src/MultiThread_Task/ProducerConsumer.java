package MultiThread_Task;

class SharedBuffer {
    int product;
    boolean available = false;
    synchronized void produce(int value, boolean wakeAll) {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        product = value;
        available = true;
        System.out.println("\nProducer produced: " + product);
        if (wakeAll) {
            System.out.println("Producer calls notifyAll()");
            notifyAll();
        } else {
            System.out.println("Producer calls notify()");
            notify();
        }
    }
    synchronized void consume(String name) {
        while (!available) {
            try {
                System.out.println(name + " is waiting...");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(name + " consumed product: " + product);
        available = false;
        notifyAll();
    }
}
public class ProducerConsumer {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();
        // Producer Thread
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                buffer.produce(i, i != 1);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        // Consumer Threads
        Thread c1 = new Thread(() -> {
            buffer.consume("Consumer 1");
        });

        Thread c2 = new Thread(() -> {
            buffer.consume("Consumer 2");
        });

        Thread c3 = new Thread(() -> {
            buffer.consume("Consumer 3");
        });

        // Start consumers first
        c1.start();
        c2.start();
        c3.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Start producer
        producer.start();
    }
}
