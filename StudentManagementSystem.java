import java.util.*; 
// Student Class 
class Student { 
    int id; 
    String name; 
    double marks; 
 
    Student(int id, String name, double marks) { 
        this.id = id; 
        this.name = name; 
        this.marks = marks; 
    } 
 
    void display() { 
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks); 
    } 
} 
 
// Main Class 
public class StudentManagementSystem { 
 
    static HashMap<Integer, Student> studentMap = new HashMap<>(); 
 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        int choice; 
 
        do { 
            System.out.println("\n--- Student Record Management System ---"); 
            System.out.println("1. Add Student"); 
            System.out.println("2. View All Students"); 
            System.out.println("3. Search Student by ID"); 
            System.out.println("4. Delete Student"); 
            System.out.println("5. Exit"); 
            System.out.print("Enter your choice: "); 
 
            try { 
                choice = sc.nextInt(); 
 
                switch (choice) { 
                    case 1: 
                        addStudent(sc); 
                        break; 
 
                    case 2: 
                        viewStudents(); 
                        break; 
 
                    case 3: 
                        searchStudent(sc); 
                        break; 
 
                    case 4: 
                        deleteStudent(sc); 
                        break; 
 
                    case 5: 
                        System.out.println("Exiting..."); 
                        break; 
 
                    default: 
                        System.out.println("Invalid choice!"); 
                } 
 
            } catch (InputMismatchException e) { 
                System.out.println("Invalid input! Please enter numbers only."); 
                sc.next(); // clear buffer 
                choice = 0; 
            } 
 
        } while (choice != 5); 
 
        sc.close(); 
    } 
 
    // Add Student 
    static void addStudent(Scanner sc) { 
        try { 
            System.out.print("Enter ID: "); 
            int id = sc.nextInt(); 
 
            if (studentMap.containsKey(id)) { 
                throw new Exception("Student ID already exists!"); 
            } 
 
            sc.nextLine(); // consume newline 
            System.out.print("Enter Name: "); 
            String name = sc.nextLine(); 
 
            System.out.print("Enter Marks: "); 
            double marks = sc.nextDouble(); 
 
            Student s = new Student(id, name, marks); 
            studentMap.put(id, s); 
 
            System.out.println("Student added successfully!"); 
 
        } catch (InputMismatchException e) { 
            System.out.println("Invalid input type!"); 
            sc.next(); 
        } catch (Exception e) { 
            System.out.println(e.getMessage()); 
        } 
    } 
 
    // View Students 
    static void viewStudents() { 
        if (studentMap.isEmpty()) { 
            System.out.println("No records found!"); 
            return; 
        } 
 
        System.out.println("\nStudent Records:"); 
        for (Student s : studentMap.values()) { 
            s.display(); 
        } 
    } 
 
    // Search Student 
    static void searchStudent(Scanner sc) { 
        try { 
            System.out.print("Enter ID to search: "); 
            int id = sc.nextInt(); 
 
            if (!studentMap.containsKey(id)) { 
                throw new Exception("Student not found!"); 
            } 
 
            studentMap.get(id).display(); 
 
        } catch (InputMismatchException e) { 
            System.out.println("Invalid input!"); 
            sc.next(); 
        } catch (Exception e) { 
            System.out.println(e.getMessage()); 
        } 
    } 
 
    // Delete Student 
    static void deleteStudent(Scanner sc) { 
        try { 
            System.out.print("Enter ID to delete: "); 
            int id = sc.nextInt(); 
 
            if (!studentMap.containsKey(id)) { 
                throw new Exception("Student not found!"); 
            } 
 
            studentMap.remove(id); 
            System.out.println("Student deleted successfully!"); 
 
        } catch (InputMismatchException e) { 
            System.out.println("Invalid input!"); 
            sc.next(); 
        } catch (Exception e) { 
            System.out.println(e.getMessage()); 
        } 
    } 
} 