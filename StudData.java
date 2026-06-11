class Student{
    int id;
    String name;
    String branch;
    String email;
    int mobile no;
    static String company="google";
    public Employee(int id,String name,float salary,String email,String role)
    {
        this.id=id;
        this.name=name;
        this.branch=branch;
        this.email=email;
        this.mobile no=mobile no;
        
    }
    public void displayDetails()
    {
        System.out.println("Id is: "+ this.id);
        System.out.println("Name is: "+ this.name);
        System.out.println("Salary is: "+ this.salary);
        System.out.println("Email is: "+ this.email);
        System.out.println("Id Role: "+ this.role); 
        System.out.println("Company is: "+ Employee.company);
     
        System.out.println("-----------------");
    }
}
    public class EmpData{
        public static void main(String args[]){
            Employee e1 = new Employee(86,"Akhii",100000,"akhii@gmail.com", "dev");
            Employee e2 = new Employee(65,"Kushi",25000,"kushi@gmail.com", "tester");
            e1.displayDetails();
            e2.displayDetails();
        
        }
    }
