import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Map<Integer,String> students = new HashMap<>();

        manager.addStudent(students,1, "Mireille");
        manager.addStudent(students, 3,"Liliane");
        manager.addStudent(students,2, "Eric");
        manager.addStudent(students,-4,"Mark");
        manager.addStudent(students,5,"");
        manager.addStudent(students,4,null);


        Map<Integer, String>sortStudents = manager.sortStudents(students);
        manager.searchStudent(students,2);
        manager.searchStudent(students,7);
        manager.searchStudent(students,-2);

        manager.removeStudent(students,3);
        manager.removeStudent(students,7);
        manager.removeStudent(students,0);


        manager.highestId(students);
        manager.lowestId(students);

    }
}