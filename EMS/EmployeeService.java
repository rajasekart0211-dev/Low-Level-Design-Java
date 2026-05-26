import java.util.*;

public class EmployeeService{

    Map<Integer, Employee> employees = new HashMap<>();
    private int id = 1;

//===========Add Employee==========
    public void addEmployee(String name,
                            String role,
                            double salary){

        Employee employee = new Employee(id,name, role, salary);
        employees.put(id, employee);
        this.id++;
        System.out.println("Employee Added successfully!");
    }

//===========Update Employee==========
    public void updateEmployee(int id, String name, String role, double salary){
        if(!employees.containsKey(id)){
            System.out.println("Employee Not Found!");
            return;
        }

        Employee employee = employees.get(id);
        employee.setName(name);
        employee.setRole(role); 
        employee.setSalary(salary);
    }

//===========Remove Employee==========
    public void removeEmployee(int id){
        if(!employees.containsKey(id)){
            System.out.println("Employee Not Found!");
            return;
        }
        employees.remove(id);
        System.out.println("Employee removed Succesfully");
    }

//===========Search Employee==========
    public void searchEmployee(int id){
        if(!employees.containsKey(id)){
            System.out.println("Employee Not Found!");
            return;
        }
        Employee employee = employees.get(id);
        System.out.println(employee.toString());
    }

//===========Display Employee==========
        public void displayEmployees(){
            if(employees.isEmpty()){
            System.out.println("No Employees Found");
            return;
        }
        System.out.println("==========List Of Employees==========\n");
        for(Map.Entry<Integer,Employee> entry : employees.entrySet()){
            System.out.println("Id: "+entry.getKey());
            System.out.println("Name: "+entry.getValue().getName());
            System.out.println("Role: "+entry.getValue().getRole());
            System.out.println("====================================");
        }
    }
//===========Mark Attendance========== 
    public void markAttendance(int id, int option){
        if(!employees.containsKey(id)){
            System.out.println("Employee Not Found!");
            return;
        }
        switch (option) {
            case 1-> markPresent(id);
            case 2->markAbsent(id);
            default->{
                        System.out.println("Invalid action");
                    }
        }

    }

//===========Mark Present==========  
    public void markPresent(int id){
        Employee employee = employees.get(id);
        employee.setIsPresent();
        System.out.println("Employee marked Present!");
    }

//===========Mark Absent==========  
    public void markAbsent(int id){
        Employee employee = employees.get(id);
        employee.setIsAbsent();
        System.out.println("Employee marked Absent!");
    }

//===========Generate Payroll==========  
    public void generatePayroll(int id){
        if(!employees.containsKey(id)){
            System.out.println("Employee Not Found!");
            return;
        }
        Employee employee = employees.get(id);
        double bonus = employee.getSalary() * 0.10;
        double tax = employee.getSalary() * 0.05;
        System.out.println("Payroll for the employee "+id);
        System.out.println("=================================");
        System.out.println("Base salary: "+employee.getSalary());
        System.out.println("Bonus: "+bonus);
        System.out.println("Tax: "+tax);
        System.out.println("Final Pay: "+(employee.getSalary() + bonus - tax));
    }

}