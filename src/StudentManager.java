import java.util.Map;
import java.util.TreeMap;

public class StudentManager {
    public void addStudent(Map<Integer, String> student,int studentId, String name){
        try {
            if (studentId<=0){
                throw new IllegalArgumentException("Student ID cannot be negative or zero");
            }
            if (name == null || name.trim().isEmpty()){
                throw new IllegalArgumentException("student name cannot be null or empty");
            }
            student.put(studentId,name);
            System.out.println("student added: ID = "+studentId+"Name: "+name);
        } catch (NullPointerException e){
            System.out.println("Error: null key or value is not allowed");
        }catch (IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        } finally {
            System.out.println("Operation Completed");
        }
    }
    public Map<Integer,String> sortStudents(Map<Integer,String>students){
        try{
            TreeMap<Integer,String> sorted = new TreeMap<>(students);
            System.out.println("students sorted by id: "+ sorted);
            return sorted;
        } catch (NullPointerException e){
            System.out.println("Error: cannot sort");
            return new TreeMap<>();
        }
    }
    public void searchStudent(Map<Integer,String> students, int studentId){
        try {
            if (studentId <= 0){
                throw new IllegalArgumentException("Id must be positive");
            }
            String name =students.get(studentId);
            if (name != null){
                System.out.println("Student Id: "+ studentId+ "name= "+ name);
            } else System.out.println("Student with id: "+studentId + "not found");
        }
        catch (IllegalArgumentException e){
            System.out.println("Error: "+ e.getMessage());
        }
    }

    public void removeStudent(Map<Integer,String> students, int studentId){
        try {
            if (studentId <= 0){
                throw new IllegalArgumentException("Id must be positive");
            }
            String removed =students.remove(studentId);
            if (removed != null){
                System.out.println("removed student: ID "+studentId +"name: "+removed);
            } else {
                System.out.println(" no student with : ID "+ studentId);
            }
        }
        catch (IllegalArgumentException e){
            System.out.println("Error: "+ e.getMessage());
        }
    }

    public void  highestId(Map<Integer,String>students){
        try {
            TreeMap<Integer,String> sorted = new TreeMap<>(students);
            Map.Entry<Integer, String> entry = sorted.lastEntry();
            if (entry != null){
                System.out.println("highest student: ID = "+entry.getKey()+" name: "+entry.getValue());
            }
        }
        catch (NullPointerException e){
            System.out.println("map contains null key");
        }
    }
    public void lowestId(Map<Integer,String> students){
        try {
            TreeMap<Integer,String> sorted = new TreeMap<>(students);
            Map.Entry<Integer,String> entry = sorted.firstEntry();
             if (entry != null){
                 System.out.println("lowest student ID: "+entry.getKey()+"name = "+ entry.getValue());
             }
        }
        catch (NullPointerException e){
            System.out.println("Map contains null key");
        }
    }
}
