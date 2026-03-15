package Selection.Function;

/**
                 {PALINDROME NUMBER :  USING FUNCTION}
 FUNCTION palindrome(n:INTEGER):INTEGER
   DECLARE a:INTEGER
   DECLARE b:INTEGER
   DECLARE num:INTEGER
   SET num:=0
   SET b:=0
 WHILE num>0
   a:=n MOD 10
   n:=n/10
   b:=b*10+a
 END WHILE
 IF b=num THEN
      RETURN true
 ELSE
      RETURN false
 END IF
 END FUNCTION
 PRINT CALL palindrome

 */


/**
public class Assignment12 {
    public static boolean palindrome(int n) {
        int a;
        int b = 0;
        int num = n;
        while (n > 0) {
            a = n % 10;
            n = n / 10;
            b = b * 10 + a;
        }
        if (b == num) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        System.out.println(palindrome(151));
    }
}
**/


/**
                   {PALINDROME NUMBER :  USING PROCEDURE}
 PROCEDURE palindrome(n:INTEGER):INTEGER
 DECLARE a:INTEGER
 DECLARE b:INTEGER
 DECLARE num:INTEGER
 SET num:=0
 SET b:=0
 WHILE num>0
     a:=n MOD 10
     n:=n/10
     b:=b*10+a
 END WHILE
 IF b=num THEN
    PRINT true
 ELSE
    PRINT false
 END IF
 END PROCEDURE
 CALL palindrome(151)
 **/


public class Assignment12 {
    public static void palindrome(int n) {
        int a;
        int b = 0;
        int num = n;
        while (n > 0) {
            a = n % 10;
            n = n / 10;
            b = b * 10 + a;
        }
        if (b == num) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }
    public static void main(String[] args) {
        palindrome(151);
    }
}