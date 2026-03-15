package Selection.Function;

/**
                         {FACTORIAL FIND :USING FUNCTION}
 FUNCTION factorial(n : INTEGER) : INTEGER
 DECLARE fact : INTEGER
 DECLARE i : INTEGER
 fact := 1
 FOR i := 1 TO n STEP 1
      fact := fact * i
 END FOR
 RETURN fact
 END FUNCTION
 PRINT  CALL factorial(5)
 **/

/**

public class Assignment8 {
        public static int factorial(int n) {
            int fact = 1;
            for(int i = 1; i <= n; i++) {
                fact = fact * i;
            }

            return fact;
        }
        public static void main(String[] args) {

            System.out.println(factorial(5));
        }
    }

 **/


/**
                                 {FACTORIAL FIND :USING PROCEDURE}
 PROCEDURE factorial(n : INTEGER)
 DECLARE fact : INTEGER
 DECLARE i : INTEGER
 fact := 1
 FOR i := 1 TO n STEP 1
       fact := fact * i
 END FOR
 PRINT fact
 END PROCEDURE
 CALL factorial(5)
 **/


public class Assignment8 {
    public static void factorial(int n) {
        int fact = 1;

        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println(fact);
    }
    public static void main(String[] args) {
        factorial(5);
    }
}