package InnerClass_Collection;
import java.util.*;

public class ArrayList_Task {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Bala");
        students.add("Kumar");
        students.add("Ravi");
        students.add("Vijay");

        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }
    }
}

