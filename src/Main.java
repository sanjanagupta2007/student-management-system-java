import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
    


    

        System.out.println("===== Student Management System =====");

        while (true) {

            try {

                System.out.println("\n===== MENU =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student By ID");
                System.out.println("4. Search Student By Name");
                System.out.println("5. Total Students");
                System.out.println("6. Sort Student");
                System.out.println("7. Update Student");
                System.out.println("8. Delete Student");
                System.out.println("9. Exit");
                System.out.println("10. Student Statistics");
                System.out.println("11. Course wise Student Count" );
                System.out.println("12. Search Student By Course");
                System.out.println("13. Export Students to CSV");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                if (choice == 1) {

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(id, name, age, course);
                    manager.addStudent(s);

                }

                else if (choice == 2) {

                    manager.viewStudents();

                }

                else if (choice == 3) {

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    manager.searchStudent(id);

                }

                else if (choice == 4) {

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    manager.searchStudentByName(name);

                }

                else if (choice == 5) {

                    manager.totalStudents();

                }

                else if (choice == 6) {

    System.out.println("1. Sort By Name");
    System.out.println("2. Sort By ID");
    System.out.print("Enter choice: ");

    int sortChoice = sc.nextInt();

    if (sortChoice == 1) {
        manager.sortStudentByName();
    } else if (sortChoice == 2) {
        manager.sortStudentById();
    } else {
        System.out.println("Invalid Choice!");
    }
}

                else if (choice == 7) {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter New Name: ");
    String name = sc.nextLine();

    System.out.print("Enter New Age: ");
    int age = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter New Course: ");
    String course = sc.nextLine();

    manager.updateStudent(id, name, age, course);

}

               else if (choice == 8) {

    System.out.print("Enter Student ID: ");
    int id = sc.nextInt();

    manager.deleteStudent(id);

}
else if (choice == 9) {

    System.out.println("Thank You!");
    break;

}
else if(choice == 10){
    manager.studentStatistics();
}
else if(choice == 11){
    manager.courseWiseCount();
}
else if(choice == 12){
    sc.nextLine();
    System.out.print("Enter Course");
    String course = sc.nextLine();
    manager.searchStudentByCourse(course);
}
else if(choice == 13){
    manager.exportToCSV();
}
            }

            catch (Exception e) {

                System.out.println("Invalid input! Please enter the correct data.");
                sc.nextLine();

            }

        }

        sc.close();

    }
}

