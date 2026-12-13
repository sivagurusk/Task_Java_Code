package Collection;

import java.util.*;

class Patient {

    int id;
    String name;
    int age;
    String contact;
    int priority;

    Patient(int id, String name, int age, String contact, int priority) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.priority = priority;
    }

    public String toString() {
        return "ID: " + id +", Name: " + name +", Age: " + age +", Contact: " + contact +", Priority: " + priority;
    }
}

public class Hospital_management_System {
    public static void main(String[] args) {
        ArrayList<Patient> patients = new ArrayList<>();

        Deque<Patient> waitingList = new ArrayDeque<>();

        HashMap<Integer, Patient> patientMap = new HashMap<>();

        PriorityQueue<Patient> emergencyQueue =
                new PriorityQueue<>(
                    Comparator.comparingInt(p -> p.priority)
                );

        HashSet<String> contacts = new HashSet<>();

        Stack<Patient> visitedPatients = new Stack<>();

        TreeSet<Integer> sortedIds = new TreeSet<>();

        TreeMap<Integer, Patient> sortedPatients = new TreeMap<>();

        // Patient Registration

        Patient p1 = new Patient(103, "Guru", 22, "9876543210", 2);
        Patient p2 = new Patient(101, "Arun", 25, "9876543211", 1);
        Patient p3 = new Patient(102, "Kumar", 30, "9876543212", 3);

        Patient[] records = {p1, p2, p3};

        for (Patient p : records) {

            patients.add(p);
            waitingList.addLast(p);
            patientMap.put(p.id, p);
            contacts.add(p.contact);
            sortedIds.add(p.id);
            sortedPatients.put(p.id, p);

            if (p.priority == 1) {
                emergencyQueue.add(p);
            }
        }

        // Display ArrayList
        System.out.println("\n--- ALL PATIENTS ---");
        for (Patient p : patients) {
            System.out.println(p);
        }

        // Deque
        System.out.println("\n--- WAITING LIST ---");
        System.out.println(waitingList);

        // HashMap
        System.out.println("\n--- PATIENT SEARCH ---");
        System.out.println(patientMap.get(101));

        // PriorityQueue
        System.out.println("\n--- EMERGENCY PATIENTS ---");
        while (!emergencyQueue.isEmpty()) {
            System.out.println(emergencyQueue.poll());
        }

        // HashSet
        System.out.println("\n--- UNIQUE CONTACT NUMBERS ---");
        System.out.println(contacts);

        // Stack
        visitedPatients.push(p1);
        visitedPatients.push(p2);

        System.out.println("\n--- RECENTLY VISITED PATIENT ---");
        System.out.println(visitedPatients.peek());

        // TreeSet
        System.out.println("\n--- SORTED PATIENT IDS ---");
        System.out.println(sortedIds);

        // TreeMap
        System.out.println("\n--- SORTED PATIENT RECORDS ---");
        for (Map.Entry<Integer, Patient> entry :
                sortedPatients.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Deque operations
        System.out.println("\n--- DEQUE OPERATIONS ---");

        waitingList.addFirst(p3);
        System.out.println("First patient added: " + waitingList.peekFirst());

        waitingList.removeLast();
        System.out.println("Waiting List: " + waitingList);
    }
}
