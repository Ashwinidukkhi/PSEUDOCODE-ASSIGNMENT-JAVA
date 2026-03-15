package Selection.Function;
/**
               {FIND CUBE:USING  FUNCTION}
 FUNCTION Cube(x : INTEGER) RETURN INTEGER
 DECLARE y : INTEGER
 y := x * x * x
 RETURN y
 END FUNCTION

 PRINT CALL Cube(3)
 **/

/**

public class Assignment1 {
     public static int cube(int x) {
         int  y = x * x * x;
         return y;
     }
    public static void main(String[] args) {
        System.out.println(cube(3));
    }
}

**/



/**

                         {FIND CUBE:USING PROCEDURE}
 PROCEDURE Cube()
 DECLARE x:INTEGER
 DECLARE y:INTEGER
 y:=x*x*x
 PRINT y
 END PROCEDURE
 CALL Cube(3)

 **/


 public class Assignment1 {
        public static void cube(int x) {
             int  y = x * x * x;
             System.out.println(y);
 }
 public static void main(String[] args) {
             cube(3);
 }
 }
