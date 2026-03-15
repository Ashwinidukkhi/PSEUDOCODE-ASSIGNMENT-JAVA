package Selection.Function;

/**
              {FIND ABSOLUTE VALUE: USING FUNCTION}
 FUNCTION abs(x : INTEGER) : INTEGER
 IF x < 0 THEN
 x := -x
 END IF
 RETURN x
 END FUNCTION
 PRINT CALL abs(-5)
 **/


/**

public class Assignment7 {
    static int abs(int x){
        if(x < 0){
            x = -x;
        }
        return x;
    }

    public static void main(String[] args){
        System.out.println(abs(-5));
    }
}

**/


/**
           {FIND ABSOLUTE VALUE:  USING PROCEDURE}
 PROCEDURE abs(x : INTEGER)
 IF x < 0 THEN
     x := -x
 END IF
     PRINT x
 END PROCEDURE
 CALL abs(-5)
 **/

 public class Assignment7 {
  public static void absolute(int x){
 if(x < 0){
 x = -x;
 }
 System.out.println(x);
 }

 public static void main(String[] args){
 absolute(-5);
 }
 }
