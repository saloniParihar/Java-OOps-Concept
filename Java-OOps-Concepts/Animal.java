 public class Animal
{
    void eat()
    {
        System.out.println("Animal is Eating .....");
    }
    void sleep()
    {
        System.out.println("Animal is sleeping...... ");
    }
}
    class Dog extends Animal{
        void bark()
        {
            System.out.println("The dog is Barking ");
        }
        public static void main (String args[])
        {
            Dog myDog = new Dog();
            myDog.eat();
            myDog.sleep();
            myDog.bark();
        }
    }
