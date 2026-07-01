import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();
    public StudentManager(){
        loadFromFile();
    }

    public void addStudent(Student student) {

    for (Student s : students) {

        if (s.getId() == student.getId()) {
            System.out.println("Student ID already exists!");
            return;
        }

    }

    students.add(student);
    saveToFile();
    System.out.println("Student added successfully!");
}
   public void viewStudents() {

    if (students.isEmpty()) {
        System.out.println("No students found.");
        return;
    }

    System.out.println("----------------------------------------------------------");
    System.out.printf("%-8s %-20s %-8s %-15s%n-22s%n", "ID", "Name", "Age", "Course", "AddedOn");
    System.out.println("----------------------------------------------------------");

    for (Student s : students) {
        System.out.printf("%-8d %-20s %-8d %-15s%n-22s%n",
                s.getId(),
                s.getName(),
                s.getAge(),
                s.getCourse(),
                s.getAddedOn());
    }

    System.out.println("----------------------------------------------------------");
}

    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                System.out.println(s);
                return;
            }

        }

        System.out.println("Student not found.");
    }
    public void searchStudentByName(String name) {

    boolean found = false;

    for (Student s : students) {

        if (s.getName().equalsIgnoreCase(name)) {
            System.out.println(s);
            found = true;
        }


    }
    
    
    if (!found) {
        System.out.println("Student not found.");
    }
}
public void totalStudents() {
    System.out.println("Total Students: " + students.size());
}


    public void updateStudent(int id, String name, int age, String course) {

        for (Student s : students) {

            if (s.getId() == id) {

                s.setName(name);
                s.setAge(age);
                s.setCourse(course);
                saveToFile();

                System.out.println("Student updated successfully!");
                return;
            }

        }

        System.out.println("Student not found.");
    }
    public void deleteStudent(int id) {

    for (Student s : students) {

        if (s.getId() == id) {
            students.remove(s);
            saveToFile();
            System.out.println("Student deleted successfully!");
            return;
        }

    }

    System.out.println("Student not found.");
}
    public void studentStatistics() {

    if (students.isEmpty()) {
        System.out.println("No students found.");
        return;
    }

    int totalAge = 0;

    Student youngest = students.get(0);
    Student oldest = students.get(0);

    for (Student s : students) {

        totalAge += s.getAge();

        if (s.getAge() < youngest.getAge()) {
            youngest = s;
        }

        if (s.getAge() > oldest.getAge()) {
            oldest = s;
        }
    }

    double averageAge = (double) totalAge / students.size();

    System.out.println("\n===== Student Statistics =====");
    System.out.println("Total Students : " + students.size());
    System.out.printf("Average Age    : %.2f\n", averageAge);
    System.out.println("Youngest       : " + youngest.getName() + " (" + youngest.getAge() + ")");
    System.out.println("Oldest         : " + oldest.getName() + " (" + oldest.getAge() + ")");
}
public void sortStudentByName() {

    Collections.sort(students, Comparator.comparing(Student::getName));

    System.out.println("Students Sorted By Name:");

    viewStudents();
}

public void sortStudentById() {

    Collections.sort(students, Comparator.comparingInt(Student::getId));

    System.out.println("Students Sorted By ID:");

    viewStudents();
}
public void courseWiseCount() {

    if (students.isEmpty()) {
        System.out.println("No students found.");
        return;
    }
   

    ArrayList<String> courses = new ArrayList<>();

    for (Student s : students) {

        String course = s.getCourse();

        if (!courses.contains(course)) {

            courses.add(course);

            int count = 0;

            for (Student st : students) {
                if (st.getCourse().equalsIgnoreCase(course)) {
                    count++;
                }
            }

            System.out.println(course + " : " + count);
        }
    }
}
public void searchStudentByCourse(String course) {

    boolean found = false;

    for (Student s : students) {

        if (s.getCourse().equalsIgnoreCase(course)) {
            System.out.println(s);
            found = true;
        }

    }

    if (!found) {
        System.out.println("No students found in this course.");
    }
}

private void saveToFile() {

    try {

        PrintWriter writer = new PrintWriter(new FileWriter("students.txt"));

        for (Student s : students) {

            writer.println(
                s.getId() + "," +
                s.getName() + "," +
                s.getAge() + "," +
                s.getCourse() + "," +
                s.getAddedOn()
            );

        }

        writer.close();

    }
    catch(IOException e){
        System.out.println("Error saving data.");
    }

}

private void loadFromFile() {

    try {

        BufferedReader reader = new BufferedReader(new FileReader("students.txt"));

        String line;

        while ((line = reader.readLine()) != null) {

    if (line.trim().isEmpty()) {
        continue;
    }

    String[] data = line.split(",");

    if (data.length < 5) {
        continue;
    }

    int id = Integer.parseInt(data[0]);
    String name = data[1];
    int age = Integer.parseInt(data[2]);
    String course = data[3];
    String addedOn = data[4];

    students.add(new Student(id, name, age, course, addedOn));
}
        reader.close();

    }
    catch (IOException e) {
        // File first time empty ho sakti hai
    }

}
public void exportToCSV() {

    try {

        PrintWriter writer = new PrintWriter(new FileWriter("students.csv"));

        writer.println("ID,Name,Age,Course,Added On");

        for (Student s : students) {

            writer.println(
                    s.getId() + "," +
                    s.getName() + "," +
                    s.getAge() + "," +
                    s.getCourse() + "," +
                    s.getAddedOn()
            );

        }

        writer.close();

        System.out.println("Students exported successfully to students.csv");

    }

    catch (IOException e) {

        System.out.println("Error exporting CSV.");

    }

}


}
