package MOD3;

import java.util.ArrayList;

public class fileread 
{
	public static void main(String[] args) 
	{
        ArrayList<String> list = new ArrayList<>();
        list.add("Karan");
        list.add("Siddharth");
        list.add("Harsh");
        list.add("Karan"); // duplicate allowed

        System.out.println("ArrayList Elements: " + list);

        // Traversing using for-each
        for (String name : list)
            System.out.println("Name: " + name);
    }
}
