package Selection.Function;

/**
                      {FIND AREA OF RECTANGLE :USING FUNCTION}
FUNCTION area(x : INTEGER, y : INTEGER) RETURN REAL
DECLARE a : REAL
a := 1/2 * x * y
RETURN a
END FUNCTION

PRINT CALL area(5,4)
**/


/**
public class Assignment2 {
public static double area(int x, int y){
    double a;
    a = 0.5 * x * y;
    return a;
}

public static void main(String[] args){
    System.out.println(area(5,4));
}
}
**/


/**
                                   {FIND AREA OF RECTANGLE :USING PROCEDURE}
 PROCEDURE area(x : INTEGER, y : INTEGER)
 DECLARE a : REAL
 a := 1/2 * x * y
 PRINT a
 END PROCEDURE
 CALL area(5,4)

 **/


 public class Assignment2 {
 public static void area(int x, int y){
 double a = 0.5 * x * y;
 System.out.println(a);
 }
 public static void main(String[] args){
 area(5,4);
 }
 }


