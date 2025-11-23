abstract class TV
{
    abstract void turnOn();
    abstract void turnOff();
}
//concreate class implementing the abstract method 
class TVRemote extends TV
{
     void turnOn()
    {
        System.out.println("TV is turned on");
    }
    void turnOff()
    {
        System.out.println("TV is turned off");
    }
}
//main class to demontrate Abstraction
public class geeks
{
public static void main(String args[])
{
   TV remote  = new TVRemote();
    remote.turnOn();
    remote.turnOff();
    
}
}
