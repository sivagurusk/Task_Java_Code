package Collection;
import java.util.*;

class Student {
	int rollNo;
    String name;
    int marks;
    String email;

    Student(int rollNo, String name, int marks, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.email = email;
    }
    public String toString() {
        return "Roll No: " + rollNo +
               ", Name: " + name +
               ", Marks: " + marks +
               ", Email: " + email;
    }
}
public class Student_Exam_Management_System {
    public static void main(String[] args) {
        ArrayList<String> studentNames = new ArrayList<>();

        Deque<Student> registrationQueue = new ArrayDeque<>();

        HashMap<Integer, Integer> marksMap = new HashMap<>();

        PriorityQueue<Student> rankingQueue =
                new PriorityQueue<>(
                    (s1, s2) -> Integer.compare(s2.marks, s1.marks)
                );

        HashSet<String> emails = new HashSet<>();

        Stack<Student> recentStudents = new Stack<>();

        TreeSet<Integer> rollNumbers = new TreeSet<>();

        TreeMap<Integer, Student> studentRecords = new TreeMap<>();

        // Student Registration

        Student s1 = new Student(103, "Guru", 85, "guru@gmail.com");
        Student s2 = new Student(101, "Arun", 95, "arun@gmail.com");
        Student s3 = new Student(102, "Kumar", 75, "kumar@gmail.com");

        Student[] students = {s1, s2, s3};

        for (Student s : students) {

            studentNames.add(s.name);
            registrationQueue.addLast(s);
            marksMap.put(s.rollNo, s.marks);
            rankingQueue.add(s);
            emails.add(s.email);
            recentStudents.push(s);
            rollNumbers.add(s.rollNo);
            studentRecords.put(s.rollNo, s);
        }

        // ArrayList
        System.out.println("\n--- STUDENT NAMES ---");
        System.out.println(studentNames);

        // Deque
        System.out.println("\n--- REGISTRATION QUEUE ---");
        System.out.println(registrationQueue);

        // HashMap
        System.out.println("\n--- STUDENT MARKS ---");
        System.out.println(marksMap);

        // PriorityQueue
        System.out.println("\n--- STUDENT RANKING ---");

        int rank = 1;

        while (!rankingQueue.isEmpty()) {

            Student s = rankingQueue.poll();

            System.out.println(
                "Rank " + rank + " : " +
                s.name + " - " + s.marks
            );

            rank++;
        }

        // HashSet
        System.out.println("\n--- UNIQUE EMAIL IDS ---");
        System.out.println(emails);

        // Stack
        System.out.println("\n--- RECENTLY ENTERED STUDENT ---");
        System.out.println(recentStudents.peek());

        // TreeSet
        System.out.println("\n--- SORTED ROLL NUMBERS ---");
        System.out.println(rollNumbers);

        // TreeMap
        System.out.println("\n--- SORTED STUDENT RECORDS ---");

        for (Map.Entry<Integer, Student> entry :
                studentRecords.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Deque Operations
        System.out.println("\n--- REGISTRATION OPERATIONS ---");

        registrationQueue.addFirst(s3);

        System.out.println("First Student: " +
                registrationQueue.peekFirst());

        registrationQueue.removeLast();

        System.out.println("Updated Queue: " + registrationQueue);
    }
}