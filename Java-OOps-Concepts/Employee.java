public class Employee {
    private String name;
    private float salary;
    //constructor
   public Employee(String name , float salary)
    {
        this.name = name;
        this.salary = salary;
    }
    //setter
   public void setName(String name)
    {
        this.name = name;
    }
    public void setSalary(float salary)
    {
        this.salary = salary;
    }
    //getter
    public String getName()
    {
        return name;
    }
    public float getSalary()
    {
        return salary;
    }
    //display function to print details:
    public void display()
    {
        System.out.println("Employee:"+name);
        System.out.println("Employee Salary:"+salary);
    }
    public static void main(String[] args) {
        System.out.println("\nEmployee Information:\n");
       Employee obj = new Employee("saloni", 60000);

       obj.display();
        
    }
}