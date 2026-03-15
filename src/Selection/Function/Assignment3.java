package Selection.Function;

/**
                     {FIND MAX OF TWO :USING FUNCTION}
FUNCTION greater(x : INTEGER, y : INTEGER) RETURN INTEGER
IF x > y THEN
RETURN x
ELSE
RETURN y
END IF
END FUNCTION
PRINT CALL greater(5, 6)
 **/


/**
public class Assignment3 {
     public static int greater(int x, int y){
        if(x > y){
            return x;
        } else{
            return y;
        }
    }

    public static void main(String[] args){
         System.out.println(greater(5,6));
    }
}
**/


/**
                      {FIND MAX OF TWO :USING PROCEDURE}
 PROCEDURE greater(x : INTEGER, y : INTEGER)
 IF x > y THEN
 PRINT x, "is greater"
 ELSE
 PRINT y, "is greater"
 END IF
 END PROCEDURE
 CALL greater(5, 6)

 **/


 public class Assignment3 {
 static void greater(int x, int y) {
 if (x > y) {
 System.out.println(x + " is greater");
 } else {
 System.out.println(y + " is greater");
 }
 }
 public static void main(String[] args) {
 greater(5, 6);
 }
 }




