package Selection;


//DECLARE x:INTEGER
//READ x
//IF x>0
//    PRINT "number is positve"
//ELSE
//    PRINT "number is negative"
//END IF


import java.util.*;
public class Assignment5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int x;
        x=sc.nextInt();
        if (x>0)
            System.out.println("number is positive");
        else
            System.out.println("number is negative");
        sc.close();
    }
}
