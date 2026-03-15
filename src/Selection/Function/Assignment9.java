package Selection.Function;
/**
                      {SUM THE SERIES 1 TO n:USING  FUNCTION}
 FUNCTION sum(n:INTEGER):INTEGER
 DECLARE s:INTEGER
 DECLARE i:INTEGER
 SET s:=0
 FOR i:=1 TO n
       s:=s+i
 END FOR
 RETURN s
 END FUNCTION
 PRINT sum(5)
 */

/**
public class Assignment9 {
    public static int sum(int n) {
        int s = 0;
        for(int i = 1; i <= n; i++) {
            s = s + i;
        }
        return s;
    }
    public static void main(String[] args) {
        System.out.println(sum(5));
    }
}
**/


/**
        {SUM THE SERIES 1 TO n: USING  PROCEDURE}
PROCEDURE sum(n:INTEGER):INTEGER
DECLARE s:INTEGER
DECLARE i:INTEGER
SET s:=0
FOR i:=1 TO n
   s:=s+i
END FOR
PRINT s
END PROCEDURE
 CALL sum(5)
 */

public class Assignment9 {
public static void sum(int n) {
    int s = 0;

    for(int i = 1; i <= n; i++) {
        s = s + i;
    }

    System.out.println(s);
}

public static void main(String[] args) {
    sum(5);
}
}