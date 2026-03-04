package Selection;
//         {GREATER SMALLER NUMBER FIND}

//DECLARE num1,num2:INTEGER
//READ num1,num1
//IF num1>num2  THEN
//       PRINT "num1 is greater "
//ELSE
//       PRINT "num2 is less"
//END IF


import java.util.*;
public class Assignment4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1,num2;
        num1=sc.nextInt();
        num2=sc.nextInt();
        if (num1>num2)
            System.out.println("num1 is greater");
        else
            System.out.println("num2 is less");
        sc.close();
    }
    
}
