package GrowAI;

public class FirstClass 
{
	String name;
    int rollNo;

    void setName(String nm)
    {
        name = nm ;
    }
    void setRollNo(int rno)
    {
        rollNo = rno ;
    }

    void displayInfo()
    {
        System.out.println(name+ " is the name of student with the roll no " + rollNo);
    }
    public static void main(String[] args)
    {
    	FirstClass st1 = new FirstClass();
    	FirstClass st2 = new FirstClass();

        st1.setName("Ankush");
        st1.setRollNo(55);

        st2.setName("Sneha");
        st2.setRollNo(65);

        st1.displayInfo();
        st2.displayInfo();


    }
	

}
