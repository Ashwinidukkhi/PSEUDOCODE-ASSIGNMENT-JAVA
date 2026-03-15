package Selection.Function;

/**
                      { FIND AREA OF TRIANGLE: USING FUNCTION}
 FUNCTION aot(b : REAL, h : REAL) RETURN REAL
 RETURN 0.5 * b * h
 END FUNCTION

 PRINT CALL aot(2, 2)
**/


/**
public class Assignment5{
     public static  double aot(double b, double h){
        return 0.5 * b * h;
    }

    public static void main(String[] args){
        System.out.println(aot(2,2));
    }
}
**/

/**
                       { FIND AREA OF TRIANGLE: USING PROCEDURE}
 PROCEDURE aot(b : REAL, h : REAL)
 PRINT 0.5 * b * h
 END PROCEDURE
 CALL aot(2,2)
**/



 public class Assignment5{
 public static void aot(double b, double h){
 System.out.println(0.5 * b * h);
 }

 public static void main(String[] args){
 aot(2,2);
 }
 }
