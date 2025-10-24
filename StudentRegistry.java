import java.util.HashMap;

public class StudentRegistry {
    private HashMap<String, Student> students;

    public StudentRegistry() {
        students = new HashMap<>();
    }

    public void addStudent(String id, String name, String department) {
        students.put(id, new Student(id, name, department));
        System.out.println("Student added: " + name);
    }

    public void findStudent(String id) {
        if (students.containsKey(id)) {
            System.out.println(students.get(id));
        } else {
            System.out.println("Student not found.");
        }
    }

    static class Student {
        String id, name, department;

        public Student(String id, String name, String department) {
            this.id = id;
            this.name = name;
            this.department = department;
        }

        @Override
        public String toString() {
            return id + " - " + name + " (" + department + ")";
        }
    }
}
