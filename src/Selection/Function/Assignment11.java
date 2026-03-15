package Selection.Function;

/**
                          {REVERSE NUMBER: USING FUNCTION}
 FUNCTION reverse(n : INTEGER) : INTEGER
 DECLARE a : INTEGER
 DECLARE b : INTEGER
 SET b := 0
 WHILE n > 0
    a := n MOD 10
    n := n / 10
    b := b * 10 + a
 END WHILE
 RETURN b
 END FUNCTION
 PRINT CALL reverse(1234)
 **/

/**
public class Assignment11 {
    public static int reverse(int n) {
        int a;
        int b = 0;
        while (n > 0) {
            a = n % 10;
            n = n / 10;
            b = b * 10 + a;
        }
        return b;
    }
    public static void main(String[] args) {
        System.out.println(reverse(1234));
    }
}
**/

/**
                   {REVERSE NUMBER: USING PROCEDURE}
 PROCEDURE reverse(n : INTEGER) : INTEGER
 DECLARE a : INTEGER
 DECLARE b : INTEGER
 SET b := 0
 WHILE n > 0
    a := n MOD 10
    n := n / 10
    b := b * 10 + a
 END WHILE
 PRINT b
 END PROCEDURE
 CALL reverse(1234)
 **/


public class Assignment11 {
    public static void reverse(int n) {
        int a;
        int b = 0;
        while (n > 0) {
            a = n % 10;
            n = n / 10;
            b = b * 10 + a;
        }
        System.out.println(b);
    }
    public static void main(String[] args) {
       reverse(1234);
    }
}