package DSA;

import java.io.*;
import java.util.List;

public class ManagementSystem {
    private graphExitEmergency objG;
    private static final String PATIENT_FILE = "patients.txt";
    private static final String EMP_FILE = "employees.txt";
    
    // المكونات الأساسية للنظام
    LinkedListRegestration objL = new LinkedListRegestration();
    QueueAppointments objQ = new QueueAppointments();
    StackReAddmition objS = new StackReAddmition();
    BSTManagementEmployee objB = new BSTManagementEmployee();

    public ManagementSystem(int vertices) {
        this.objG = new graphExitEmergency(vertices);
    }

    // ================= PATIENT REGISTRATION (LINKED LIST) =================

    public void add(int id, String name, int age, String ailment) {
        // 1. الأساسيات: التحقق من القيم المدخلة
        if (id <= 0) {
            System.out.println("Error: ID must be a positive number.");
            return;
        }
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Error: Patient name cannot be empty.");
            return;
        }
        if (age <= 0 || age > 120) {
            System.out.println("Error: Please enter a valid age (1-120).");
            return;
        }

        // 2. التحقق من فرادة الـ ID (Uniqueness Check)
        // إذا كان المريض موجوداً مسبقاً، نمنع التكرار لضمان سلامة البيانات
        if (objL.searchPatient(id)) {
            System.out.println("System Note: Patient with ID " + id + " is already in the system.");
            System.out.println("Action: If this is a re-admission, please use the Stack (Option 3) or update the current record.");
            return; 
        }

        // 3. الإضافة والحفظ في حال كان البيانات سليمة والـ ID جديد
        Patient patient = new Patient(id, name, age, ailment);
        objL.add(patient);
        savePatientToFile(patient);
        System.out.println("Success: Patient '" + name + "' has been registered.");
    }

    private void savePatientToFile(Patient p) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATIENT_FILE, true))) {
            writer.write(p.getId() + "," + p.getName() + "," + p.getAge() + "," + p.getAilment());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Critical Error: Failed to write patient data to file.");
        }
    }

    public void loadPatientsFromFile() {
        File file = new File(PATIENT_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                
                if (data.length == 4) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        int age = Integer.parseInt(data[2].trim());
                        String ailment = data[3].trim();
                        objL.add(new Patient(id, name, age, ailment));
                    } catch (NumberFormatException e) {
                        System.out.println("Warning: Skipping malformed record in file.");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error: Could not read patient file.");
        }
    }

    // ================= APPOINTMENTS (QUEUE) =================

    public void enqueue(int id, String name, int age, String ailment) {
        if (id <= 0 || name.trim().isEmpty()) {
            System.out.println("Error: Invalid appointment data provided.");
            return;
        }
        objQ.enqueue(new Patient(id, name, age, ailment));
    }

    public void dequeue() {
        objQ.dequeue();
    }

    public void displayQ() {
        objQ.displayQueue();
    }

    // ================= RE-ADMISSION (STACK) =================
    // هذا الجزء هو الحل المثالي لمن يدخل المستشفى أكثر من مرة بحالات مختلفة
    public void push(int id, String name, int age, String ailment) {
        if (id <= 0) return;
        objS.push(new Patient(id, name, age, ailment));
    }

    public void pop() {
        objS.pop();
    }

    public void peek() {
        objS.peek();
    }

    public void displayS() {
        objS.displayS();
    }

    // ================= EMPLOYEE MANAGEMENT (BST) =================

    public void insertEMP(int id, String name, String department) {
        if (id <= 0 || name.trim().isEmpty() || department.trim().isEmpty()) {
            System.out.println("Error: Employee data is incomplete or invalid.");
            return;
        }
        
        // كلاس BSTManagementEmployee سيتعامل مع الـ Duplicate ID داخلياً كما هو مبرمج
        objB.insertEmp(id, name, department);
        saveEmployeeToFile(new Employee(id, name, department));
    }

    private void saveEmployeeToFile(Employee e) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EMP_FILE, true))) {
            writer.write(e.id + "," + e.name + "," + e.department);
            writer.newLine();
        } catch (IOException ex) {
            System.out.println("Critical Error: Failed to save employee record.");
        }
    }

    public void loadEmployeesFromFile() {
        File file = new File(EMP_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        objB.insertEmp(id, data[1].trim(), data[2].trim());
                    } catch (NumberFormatException e) { /* تجاهل الأسطر الخاطئة */ }
                }
            }
        } catch (IOException e) {
            System.out.println("Error: Could not read employee file.");
        }
    }

    public void DisplayInOrder() {
        objB.DisplayInOrder();
    }

    public void seachEmpBstID(int id) {
        objB.searchById(id);
    }

    // ================= EMERGENCY EXIT (GRAPH) =================

    public void addVert(int source, int destination, int weight) {
        if (weight <= 0) {
            System.out.println("Error: Distance/Weight must be positive.");
            return;
        }
        objG.add(source, destination, weight);
    }

    public void Dijkstra(int source) {
        if (source < 0) {
            System.out.println("Error: Source vertex cannot be negative.");
            return;
        }
        objG.dijkstra(source);
    }

    // ================= UTILITIES =================

    public void dischargePatient(int id) {
        // حذف من القائمة المرتبطة (Memory)
        objL.removeDis(id, true);
        // تحديث الملف (Disk) ليعكس الحالة الجديدة
        rewritePatientFile();
    }

    private void rewritePatientFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATIENT_FILE))) {
            List<Patient> allPatients = objL.getAllPatients();
            for (Patient p : allPatients) {
                writer.write(p.getId() + "," + p.getName() + "," + p.getAge() + "," + p.getAilment());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Failed to synchronize file data after discharge.");
        }
    }

    public void searchP(int id) {
        objL.searchPatient(id);
    }
    public void displayL() {
    	objL.display();
    }
    public void sorting() {
        objL.sortID();
    }
}