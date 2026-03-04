package Selection;

//DECLARE x,y:INTEGER
//READ x,y
//IF x>0  AND   THEN
//     PRINT "find"
//ELSE IF  x<0 AND y>0 THEN
//     PRINT "second"
//ELSE IF x<0 AND y<0  THEN
//     PRINT  "Third"
//ELSE  IF   x>0 AND y<0 THEN
//     PRINT  "Fourth"
//ELSE
//     PRINT "Origin"
//END IF


import java.util.*;
public class Assignment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x, y;
        x = sc.nextInt();
        y = sc.nextInt();
        if (x > 0 && y > 0) {
            System.out.println("first");
        } else if (x < 0 && y > 0) {
            System.out.println("second");
        } else if (x < 0 && y < 0) {
            System.out.println("third");
        } else if (x > 0 && y < 0) {
            System.out.println("fourth");
        } else {
            System.out.println("origin");
        }
        sc.close();
    }
}
