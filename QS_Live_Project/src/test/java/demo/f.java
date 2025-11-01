package demo;

import java.util.LinkedList;

public class f 
{

    public static void main(String [] args) 
    {
        LinkedList<String>LinkCode = new LinkedList<>();
        LinkCode.add("Task1");
        LinkCode.add("Task2");
        LinkCode.add("Task3");
        
       System.out.println("Task :"+LinkCode);
       
       LinkCode.addFirst("Task0");
       LinkCode.addLast("Task4");
       
       System.out.println("All Added Tasks :"+LinkCode);
       
       LinkCode.removeFirst();
       LinkCode.removeLast();
       
       System.out.println("After removing the tasks : "+LinkCode);
    }

}
