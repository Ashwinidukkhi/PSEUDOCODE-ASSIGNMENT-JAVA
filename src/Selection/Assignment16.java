package Selection;
/**
{TABLE PRINT: USING FOR LOOP}
//DECLARE x:INTEGER
//READ x
//FOR i:=1 TO 10 STEP1
//        PRINT x*i
//END FOR
 **/


import java.util.*;
public class Assignment16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x;
        System.out.print("Enter a number: ");
        x = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(x * i);
        }

        sc.close();
    }
}
