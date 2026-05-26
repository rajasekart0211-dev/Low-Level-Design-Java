class Employee{
    private final int id;
    private String Name;
    private String Role;
    private double Salary;
    private boolean isPresent;

    //==========Constructor================
    Employee(int id,
            String name,
            String role,
            double salary
                ){
        this.id = id;
        this.Name = name;
        this.Role = role;
        this.Salary = salary;
    }

    //=========Getter Methods=============
    public int getId(){
        return id;
    }

    public String getName(){
        return Name;
    }

    public String getRole(){
        return Role;
    }

    public double getSalary(){
        return Salary;
    }

    public boolean getIsPresent(){
        return isPresent;
    }

    //=======Setter Methods==============
    public void setName(String name){
        this.Name = name;
    }

    public void setRole(String role){
        this.Role = role;
    }

    public void setSalary(double salary){
        this.Salary = salary;
    }

    public void setIsPresent(){
        this.isPresent = true;
    }

    public void setIsAbsent(){
        this.isPresent = false;
    }

    @Override
    public String toString(){
        return "\nName: "+ Name +
                "\nRole: "+ Role +
                "\nSalary: "+ Salary + "\n"+
                (isPresent? "Present Today" : "Absent Today");
    }
}