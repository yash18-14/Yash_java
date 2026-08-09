class Base1{
    Base1(){
        System.out.println("Iam base1 constructor");
    }
}
class Base2 extends Base1{
    Base2(){
        System.out.println("Iam base2 constructor");
    }
}
class Base3 extends Base2{
    Base3(){
        System.out.println("Iam base3 constructor");
    }
}


public class ConsInherit{
    public static void main(String[] args){
        Base3 b = new Base3();
        System.out.println(b);
    }

}