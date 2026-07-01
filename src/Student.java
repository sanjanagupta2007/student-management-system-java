import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Student{
    private int id;
    private String name;
    private int age;
    private String course;
    private String addedOn;
public Student(int id, String name, int age, String course){
    this.id = id;
    this.name = name;
    this.age = age;
    this.course = course;
    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

this.addedOn = LocalDateTime.now().format(formatter);
}
public Student(int id, String name, int age, String course, String addedOn) {
    this.id = id;
    this.name = name;
    this.age = age;
    this.course = course;
    this.addedOn = addedOn;
}
public int getId(){
    return id;
}
public String getName(){
    return name;
}
public int getAge(){
    return age;
}
public String getCourse(){
    return course;
}
public String getAddedOn(){
    return addedOn;
}
public void setName(String name) {
    this.name = name;
}

public void setAge(int age) {
    this.age = age;
}

public void setCourse(String course) {
    this.course = course;
}
@Override
public String toString() {
    return "ID: " + id +
           ", Name: " + name +
           ", Age: " + age +
           ", Course: " + course+
           ", Added On: " + addedOn;
}
}
