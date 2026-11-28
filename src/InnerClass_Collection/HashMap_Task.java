package InnerClass_Collection;
import java.util.*;

public class HashMap_Task {
    public static void main(String[] args) {

        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Arun");
        employees.put(102, "Bala");
        employees.put(103, "Kumar");
        employees.put(104, "Ravi");
        employees.put(105, "Vijay");

        for (Map.Entry<Integer, String> entry : employees.entrySet()) {

            System.out.println("Employee ID: " + entry.getKey() +", Employee Name: " + entry.getValue());
        }
    }
}



