class Employee{
    int id;
    String name;
    public void setname(String n){
        name = n;
    }
    public void setid(int i){
        id = i;
    }
}
public class Oops{
    
    public static void main(String[] args){
        Employee rohit = new Employee();
        rohit.setname("Yash");
        rohit.setid(45);
        System.out.println(rohit.name);
        System.out.println(rohit.id);

    }
}