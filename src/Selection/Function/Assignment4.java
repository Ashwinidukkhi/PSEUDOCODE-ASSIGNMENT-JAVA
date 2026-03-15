package Selection.Function;
/**
                   {ADD NUMBERS: USING FUNCTION}
FUNCTION add(a:INTEGER ,b:INTEGER):INTEGER
          RETURN a+b
 END FUNCTION
 PRINT CALL add(2,3)
 **/


/**
 public class Assignment4 {
    public  static int add(int a,int b){
         return a+b;

    }
    public static void main(String[] args) {
        System.out.println(add(2,3));
    }
}
**/


/**
                  {ADD NUMBERS: USING PROCEDURE}
 PROCEDURE add(a:INTEGER,b:INTEGER):INTEGER
          PRINT a+b
 END PROCEDURE
CALL add(3,4)
 **/


public class Assignment4 {
    public  static void add(int a,int b){
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        add(3,4);
    }
}

