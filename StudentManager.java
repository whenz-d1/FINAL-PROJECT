package studentrecordsystems;

import java.util.ArrayList;
import java.util.HashMap;

public class StudentManager {

    private ArrayList<Student> studentList;
    private HashMap<String, Student> studentMap;

    public StudentManager() {
        studentList = new ArrayList<>();
        studentMap = new HashMap<>();
    }

    
    public void addStudent(Student student) {
        if (studentMap.containsKey(student.getId())) {
            System.out.println("Student ID already exists.");
            return;
        }
        studentList.add(student);
        studentMap.put(student.getId(), student);
        System.out.println("Student added successfully.");
    }

    
    public void searchStudent(String id) {
        if (studentMap.containsKey(id)) {
            System.out.println(studentMap.get(id));
        } else {
            System.out.println("Student not found.");
        }
    }

  
    public void deleteStudent(String id) {
        if (studentMap.containsKey(id)) {
            Student s = studentMap.get(id);
            studentList.remove(s);
            studentMap.remove(id);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void sortByName() {
        int n = studentList.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (studentList.get(j).getName()
                        .compareToIgnoreCase(studentList.get(j + 1).getName()) > 0) {

                    Student temp = studentList.get(j);
                    studentList.set(j, studentList.get(j + 1));
                    studentList.set(j + 1, temp);
                }
            }
        }
        System.out.println("Students sorted by name.");
    }


    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}

