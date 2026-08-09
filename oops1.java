class Employee1{
    int salary;
    String name;
    public int getsalary(){
        return salary;
    }
    public void setname(String n){
        name = n;
    }
    public String getname(){
        return name;
    }
    
}
public class oops1{
    
    public static void main(String[] args){
        Employee1 rohit = new Employee1();
        rohit.setname("CodeWithYash");
        rohit.getname();
        rohit.salary = 45000;
        System.out.println(rohit.getsalary());
        System.out.println(rohit.getname());


    }
}