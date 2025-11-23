class parent {
    // Overloaded Method _ Compile time polyMorphism
    public void func() {
        System.out.println("Parent Function()");
    }

    // Overloaded Method (Same name differnt , parameter)
    public void func(int a) {
        System.out.println("Parent function():" + a);
    }
}

class child extends parent {
    // Method overriding
    public void func(int a) {
        System.out.println("Child class function():" + a);
    }

}

public class Polymorphism {
    public static void main(String args[]) {
        parent obj = new parent();
        obj.func();
        obj.func(10);
        child obj1 = new child();
        obj1.func(20);
        // dynamic dispatch
        parent polymorphismObj = new child();
        polymorphismObj.func(30);
    }
}