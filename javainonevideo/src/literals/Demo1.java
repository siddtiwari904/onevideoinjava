package literals;

public class Demo1 {
    public static void main(String[] args) {
        Father f = new Father();
        f.excute();
    }
}
class Father{
    void Display(){
        System.out.println("Siddhant");
    }
    void excute(){
        this.Display();
    }
}