package Selection;
//     {MARK GRADING ACCORDING PERCENT}

//DECLARE cd,cn,dbms,ml:INTEGER
//DECLARE per:REAL
//  per:=(cd+cn+dbms+pm+ml)/5
//IF per>=90
//     PRINT "A+"
//ELSE IF per>=80
//     PRINT "A"
//ELSE IF per>=70
//     PRINT  "B+"
//ELSE IF per >=70
//     PRINT "B"
//ELSE IF per >=60
//     PRINT "C+"
//ELSE IF per >=50
//     PRINT "C"
//ELSE
//     PRINT "D"
//END IF

import java.util.*;
public class Assignment3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cd = sc.nextInt();
        int cn = sc.nextInt();
        int dbms = sc.nextInt();
        int pm = sc.nextInt();
        int ml = sc.nextInt();
        float per = (cd + cn + dbms + pm + ml) / 5;
        if (per >= 90) {
            System.out.println("A+");
        } else if (per >= 80) {
            System.out.println("A");
        } else if (per >= 70) {
            System.out.println("B+");
        } else if (per >= 60) {
            System.out.println("B");
        } else if (per >= 50) {
            System.out.println("C+");
        } else if (per >= 40) {
            System.out.println("C");
        } else {
            System.out.println("D");
        }
        sc.close();
    }
}