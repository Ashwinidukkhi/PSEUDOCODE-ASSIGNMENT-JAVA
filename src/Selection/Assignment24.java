package Selection;
//{i/p:1 2 3 4  |check:2 is present or not }


//DECLARE num,a,d : INTEGER
//DECLARE found:BOOLEAN
//SET found :=FALSE
//READ num
//READ d
//WHILE num>0
//      a:=num MOD 10
//      IF a==d THEN
//            found:=TRUE
//      BREAK
//      END IF
//          num:=num/10
//END WHILE
//IF found ==TRUE  THEN
//        PRINT "Present"
//ELSE
//        PRINT "Not Present"
//END IF


import java.util.*;
public class Assignment24 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num, a, d;
        boolean found = false;

        System.out.print("enter number: ");
        num = sc.nextInt();

        System.out.print(" enter search digit: ");
        d = sc.nextInt();

        while (num > 0) {
            a = num % 10;

            if (a == d) {
                found = true;
                break;
            }

            num = num / 10;
        }

        if (found == true) {
            System.out.println("Present");
        } else {
            System.out.println("Not Present");
        }
        sc.close();
    }
}