import java.util.*;

class EmployeeManagementSystem{
    static Scanner sc = new Scanner(System.in);
    EmployeeService employeeService = new EmployeeService();
    LeaveRequestService leaveRequestService = new LeaveRequestService();

    public  void start(){
        while(true){
            System.out.println("Choose an option:");
            System.out.println("======================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Mark Attendance");
            System.out.println("7. Apply Leave");
            System.out.println("8. View Leave Requests");
            System.out.println("9. Generate Payroll");
            System.out.println("10. Verify leave status");
            System.out.println("11. Exit");

            int option = sc.nextInt();
            sc.nextLine();
            switch (option) {
                case 1 -> addEmployee();
                case 2 -> updateEmployee();
                case 3 -> removeEmployee();
                case 4 -> searchEmployee();
                case 5 -> employeeService.displayEmployees();
                case 6 -> markAttendance();
                case 7 -> applyLeave();
                case 8 -> leaveRequestService.displayLeaveRequests();
                case 9 -> generatePayroll();
                case 10 -> changeStatus();
                case 11 -> {
                            System.out.println("Exited\n Thank you!");
                            return;
                            }
                default->System.out.println("Invalid option!");
            }    
            
        }
    }

    public void addEmployee(){
        System.out.println("Enter the name: ");
        String name = sc.nextLine();

        System.out.println("Enter the role: ");
        String role = sc.nextLine();

        System.out.println("Enter the salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        employeeService.addEmployee(name, role, salary);
    }

    public void updateEmployee(){
        System.out.println("Enter the id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the name: ");
        String name = sc.nextLine();

        System.out.println("Enter the role: ");
        String role = sc.nextLine();

        System.out.println("Enter the salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        employeeService.updateEmployee(id, name, role, salary);
    }

    public void removeEmployee(){
        System.out.println("Enter the id: ");
        int id = sc.nextInt();
        sc.nextLine();

        employeeService.removeEmployee(id);
    }

    public void searchEmployee(){
        System.out.println("Enter the id: ");
        int id = sc.nextInt();
        sc.nextLine();

        employeeService.searchEmployee(id);
    }

    public void markAttendance(){
        System.out.println("Enter the id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the option:");
        System.out.println("1. Mark Present");
        System.out.println("2. Mark Absent");
        int option = sc.nextInt();
        sc.nextLine();

        employeeService.markAttendance(id, option);
    }

    public void applyLeave(){
        System.out.println("Enter the employeeId: ");
        int empId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the Reason: ");
        String reason = sc.nextLine();

        System.out.println("Enter the number of days:");
        int days = sc.nextInt();

        leaveRequestService.applyLeave(empId, reason, days);
    }

    public void changeStatus(){
        System.out.println("Enter the Leave Request id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the option:");
        System.out.println("1. Approve Leave");
        System.out.println("2. Reject Leave");
        int option = sc.nextInt();
        sc.nextLine();

        leaveRequestService.changeStatus(id, option);
    }

    public void generatePayroll(){
        System.out.println("Enter the id: ");
        int id = sc.nextInt();
        sc.nextLine();

        employeeService.generatePayroll(id);
    }

    public static void main(String[] args) {
        EmployeeManagementSystem employeeManagementSystem = new EmployeeManagementSystem();
        employeeManagementSystem.start();
    }
}