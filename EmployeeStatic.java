public class EmployeeStatic {
    int Emp_ID;
    static String Org;
    static void details(){
        System.out.println("ID:"+Org);
    }
    
    public static void main(String[] args) {
        {
            EmployeeStatic.Org="KIET";
            EmployeeStatic es=new EmployeeStatic();
            es.Emp_ID=101;
            details();

            
        }

    }
}