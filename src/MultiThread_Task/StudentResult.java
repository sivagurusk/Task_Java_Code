package MultiThread_Task;

class Result {
    boolean published = false;
    synchronized void checkResult(String name) {
        System.out.println(name + " is waiting for results");
        while (!published) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(name + " received the result!");
    }
    synchronized void publishResult() {
        System.out.println("\nTeacher is publishing results...");
        published = true;
        System.out.println("Results Published!");
        notifyAll();
    }
}
public class StudentResult {
    public static void main(String[] args) {
        Result result = new Result();
        Thread s1 = new Thread(() -> {
            result.checkResult("Student 1");
        });

        Thread s2 = new Thread(() -> {
            result.checkResult("Student 2");
        });

        Thread s3 = new Thread(() -> {
            result.checkResult("Student 3");
        });

        s1.start();
        s2.start();
        s3.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Thread teacher = new Thread(() -> {
            result.publishResult();
        });

        teacher.start();
    }
}