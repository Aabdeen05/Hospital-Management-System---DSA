package DSA;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static ManagementSystem system;

    public static void main(String[] args) {

        int vertices = readInt("Enter number of emergency locations (vertices): ");
        system = new ManagementSystem(vertices);

        system.loadPatientsFromFile();
        system.loadEmployeesFromFile();

        boolean running = true;

        while (running) {

            showMainMenu();
            int choice = readInt("Choose option: ");

            switch (choice) {

                case 1:
                    patientMenu();
                    break;

                case 2:
                    appointmentMenu();
                    break;

                case 3:
                    stackMenu();
                    break;

                case 4:
                    employeeMenu();
                    break;

                case 5:
                    graphMenu();
                    break;

                case 6:
                    System.out.println("System shut down.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option!");
            }

            if (running) {
                System.out.println("Press Enter to continue.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    /* ================= MAIN MENU ================= */
    private static void showMainMenu() {

        System.out.println("\n========================================");
        System.out.println("      HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Patient Management (LinkedList)");
        System.out.println("2. Appointments (Queue)");
        System.out.println("3. Re-Admission (Stack)");
        System.out.println("4. Employee Management (BST)");
        System.out.println("5. Emergency Exit (Graph)");
        System.out.println("6. Exit");
        System.out.println("----------------------------------------");
    }

    /* ================= Patient Management Using Linked List ================= */
    private static void patientMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("----- PATIENT MANAGEMENT -----");
            System.out.println("1. Register Patient");
            System.out.println("2. Remove Patient");
            System.out.println("3. Search Patient");
            System.out.println("4. Display Patients");
            System.out.println("5. Sort Patients by ID");
            System.out.println("6. Back");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    int removeID = readInt("Enter Patient ID: ");
                    system.dischargePatient(removeID);
                    break;

                case 3:
                    int searchID = readInt("Enter Patient ID: ");
                    system.searchP(searchID);
                    break;

                case 4:
                    system.displayL();
                    break;

                case 5:
                    system.sorting();
                    System.out.println("Patients sorted successfully.");
                    break;

                case 6:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void registerPatient() {

        int id = readInt("Enter ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        int age = readInt("Enter Age: ");

        if (age <= 0) {
            System.out.println("Age must be positive!");
            return;
        }

        System.out.print("Enter Ailment: ");
        String ailment = scanner.nextLine();

        system.add(id, name, age, ailment);

        System.out.println("Patient Registered Successfully!");
    }

    /* ================= Appointments Using Queue ================= */
    private static void appointmentMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n----- APPOINTMENTS (QUEUE) -----");
            System.out.println("1. Add Appointment");
            System.out.println("2. Remove Appointment");
            System.out.println("3. Display Appointments");
            System.out.println("4. Back");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1:
                    addPatientToQueue();
                    break;

                case 2:
                    system.dequeue();
                    break;

                case 3:
                    system.displayQ();
                    break;

                case 4:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addPatientToQueue() {

        int id = readInt("Enter ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        int age = readInt("Enter Age: ");
        System.out.print("Enter Ailment: ");
        String ailment = scanner.nextLine();

        system.enqueue(id, name, age, ailment);

        System.out.println("Appointment Added Successfully!");
    }

    /* ================= RE-Admission Using Stack ================= */
    private static void stackMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("----- RE-ADMISSION STACK -----");
            System.out.println("1. Add Patient for Re-Admission");
            System.out.println("2. Process Last Re-Admitted Patient");
            System.out.println("3. View Last Re-Admitted Patient");
            System.out.println("4. Show Re-Admission List");
            System.out.println("5. Back");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1:
                    addPatientToStack();
                    break;

                case 2:
                    system.pop();
                    break;

                case 3:
                    system.peek();
                    break;

                case 4:
                    system.displayS();
                    break;

                case 5:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addPatientToStack() {

        int id = readInt("Enter ID: ");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        int age = readInt("Enter Age: ");
        System.out.print("Enter Ailment: ");
        String ailment = scanner.nextLine();

        system.push(id, name, age, ailment);

        System.out.println("Patient added to stack!");
    }

    /* ================= Employee Management Using BST================= */
    private static void employeeMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n----- EMPLOYEE MANAGEMENT (BST) -----");
            System.out.println("1. Insert Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Back");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1:

                    int id = readInt("Enter ID: ");
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    system.insertEMP(id, name, dept);

                    System.out.println("Employee Inserted Successfully!");
                    break;

                case 2:
                    system.DisplayInOrder();
                    break;

                case 3:

                    int searchID = readInt("Enter ID: ");
                    system.seachEmpBstID(searchID);
                    break;

                case 4:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // ================= Emergency Exit Using Graph =================
    private static void graphMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("----- EMERGENCY EXIT -----");
            System.out.println("1. Add Edge");
            System.out.println("2. Run Dijkstra");
            System.out.println("3. Back");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1:

                    int s = readInt("Source: ");
                    int d = readInt("Destination: ");
                    int w = readInt("Weight: ");

                    system.addVert(s, d, w);

                    System.out.println("Edge Added Successfully!");
                    break;

                case 2:

                    int source = readInt("Enter Source: ");
                    system.Dijkstra(source);
                    break;

                case 3:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}