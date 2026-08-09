public class Ex_pr05{
    public static void main(String[] args){
        String name = "Abhishek";
        System.out.println(name.toLowerCase());
        String l = "Hello   buddy";
        System.out.println(l.replace(" ", "_"));
        String letter = "Dear <|name|>, Trans a lot";
        System.out.println(letter.replace("<|name|>", "Yash"));
        String a = "Hello my name is  Abhi   how are you!";
        System.out.println(a.indexOf("  "));
        System.out.println(a.indexOf("   "));
    }
}