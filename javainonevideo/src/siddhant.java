
class Parents{
    static void show(){
        System.out.println("hello parents");
    }
}
class child extends Parents{
    static void show(){
        System.out.println("hello child");
    }
}

public class siddhant {
    public static void main(String[] args) {
        Parents ch  = new child();
        ch.show();
    }
}
