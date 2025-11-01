package demo;

import java.util.Set;
import java.util.HashSet;
public class SetProgram
{
    public static void main(String [] aaags)
    {
        Set<String>set = new HashSet<>();
        set.add("Ankush");
        set.add("Aryan");
        set.add("Rohit");
        set.add("Ankush");
    
    for(String name:set)
    {
        System.out.println(name);
        
    }
    
    String isnamepresent = "Akush";
    
    if(set.contains(isnamepresent))
    {
        System.out.println("the name is present");
    }
    else
    {
        System.out.println("the name is not present");
    }
    
    set.remove("Ankush");
    System.out.println("After removing : "+set);
    }
}