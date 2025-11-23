import java.io.FileWriter;
import java.io.IOException;
public class WriteFile
{
    public static void main(String args[])
    {
       /*  try{
            FileWriter f = new FileWriter("demo.text",);
            f.write("Hello - This is my first java File Handling programme:");
            f.close();
        }catch(IOException e)
        {
            System.out.println("Error Occured:");
            e.printStackTrace();
        }
    }
}*/
//agar hame kuchh append means add karna he  file me to ese karenge

try{
    FileWriter f = new FileWriter("demo.text",true);
   f.write("\nAnd My name is Saloni:");
    f.close();
}catch(IOException e){
    System.out.println("Errrr Occured:");
    e.printStackTrace();

}

}
}
