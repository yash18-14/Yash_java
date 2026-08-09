class GetSet{
    private String name;
    private int id;
    public void setname(String n){
        name = n;
    }
    public void setid(int i){
        id = i;
    }
    public String getname(){
        return name;
    }
    public int getid(){
        return id;
    }
}
public class getterSetter{
    
    public static void main(String[] args){
        GetSet rohit = new GetSet();
        rohit.setname("CodeWithYash");
        rohit.setid(45);
        System.out.println(rohit.getname());
        System.out.println(rohit.getid());

    }
}