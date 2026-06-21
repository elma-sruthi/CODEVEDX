public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Student Management System...");
        StudentDAO.addStudent("Sruthi", "sruthi@email.com");
        StudentDAO.addStudent("Rahul", "rahul@email.com");
        StudentDAO.viewStudents();
        System.out.println("\nDeleting student with ID 2...");
        StudentDAO.deleteStudent(2);
        StudentDAO.viewStudents();
    }
}