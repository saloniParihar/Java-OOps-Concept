
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;
public class Frameworks
{
   /*  public static void main(String args[])
    {
    ArrayList<Integer> list = new ArrayList<Integer>();
  // 1.Insert Elements 
    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40);
    System.out.println(list);
    //2. index par 99
    list.add(1, 99);
    System.out.println(list);
    //3.get
    System.out.println(list.get(4));
    //4.replace
    list.set(1,200);
    System.out.println(list);
    //list.remove
    list.remove(1);
    System.out.println(list);
    //element remove
    list.remove(Integer.valueOf(20));
    System.out.println(list);
    //size
    System.out.println(list.size());
    //contains
    System.out.println(list.contains(10));
    //list.isEmpty
    System.out.println(list.isEmpty());
    //clear
   // list.clear();
    //System.out.println(list);
   // System.out.println(list);
   System.out.println( "  ");
    for(int i = 0; i<list.size(); i++)
    {
        System.out.println(list.get(i)); 
    }
    System.out.println( "  ");
    //for each loop
    for(int num: list)
    {
        System.out.println(num);
    }
    System.out.println( "  ");
    //Iterator 
    Iterator<Integer> it = list.iterator();
    while(it.hasNext()){
        System.out.println(it.next());


    }


    }
}*/
/*public static void main(String args[])
{
    //creation
    HashSet<Integer> set = new HashSet<Integer>();
    //Insrtion
    set.add(10);
    set.add(20);
    set.add(30);
    set.add(40);
    System.out.println(set);
    //Search - contains 
    System.out.println(set.contains(30));
    System.out.println("  ");
    //Iterator
    Iterator <Integer> it = set.iterator();
    while(it.hasNext())
    {
        System.out.println(it.next());
    }
    System.out.println("  ");
    //for each
    for(int num : set)
    {
        System.out.println(num);
    }
    System.out.println("  ");
    //size
    System.out.println(set.size());



}
}*/
/*public static void main(String args[])
{
    HashMap<String , Integer> map = new HashMap<>();
    //insert
    map.put("India",190);
    map.put("China",180);
    map.put("Brazil",130);
    System.out.println(map);
    //contain search
    System.out.println(map.containsKey("India"));
    System.out.println(map.containsValue(190));
    //access
    System.out.println(map.get("India"));
    //remove

}
}*/
//Stack Framework
/*public static void main(String args[])
{
    Stack<Integer> s = new Stack<>();
    s.push(1);
    s.push(2);
    s.push(3);
    s.push(4);
    //System.out.println(s);

    while(!s.isEmpty())
    {
        System.out.println(s.peek());
        s.pop();
    }
    int position = s.search(4);
    System.out.println("The element is situated at:"+position);
}
}*/
public static void main(String args[])
{
    Stack<Integer> s = new Stack<Integer>();
    s.push(1);
    s.push(20);
    s.push(30);
    s.push(40);
    System.out.println(s);
    System.out.println("  ");
    while(!s.isEmpty())
    {
        System.out.println(s.peek());
    s.pop();
    }
    System.out.println("Top Element peek()" +s.peek());
    System.out.println("Remove Top Elements Pop()"+s.pop());
    System.out.println("Stack after pop:"+s);
}


}
