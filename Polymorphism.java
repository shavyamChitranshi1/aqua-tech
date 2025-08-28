class EmployeePoly{
    String Emp_name;
    void details(){
        System.out.println("Name: "+Emp_name);
    }
    void details(int salary){
        System.out.println("Salary: "+salary);
    }
    void details(String company){
        System.out.print("Institute  name: " +company);
    }
    public class PolyMorphism{

        public static void main(String[] args){
            EmployeePoly ep=new EmployeePoly();
            ep.Emp_name="Arun";
            ep.details();
            ep.details()
        }
    }



}
