import java.io.File;
import java.io.IOException;
public class CreateFile 
    {

 public static void main(String args[])
 {

try
{
File f = new File("demo.text");
if(f.createNewFile())
{
    System.out.println("File created successfully:"+f.getName());
}
else
{
    System.out.println("File already exist");
}
}catch(IOException e){
    {
        System.out.println("Error Occured:");
        e.printStackTrace();

    }

}
}
}

    

