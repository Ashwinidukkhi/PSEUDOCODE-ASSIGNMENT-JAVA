package Selection.Function;

/**
                       {FIND MAX USING IF/ELSE : USING FUNCTION}
 FUNCTION max(a:INTEGER,b:INTEGER):INTEGER
 DECLARE c:INTEGER
   IF  a>b  THEN
      c:=a
   else
      c:=b
   END IF
 RETURN c

 END FUNCTION
 PRINT CALL max(23,6)
 **/


/**
public class Assignment6 {
   public static int max(int a, int b){
        int c;
        if(a > b){
            c = a;
        } else {
            c = b;
        }
        return c;
    }
    public static void main(String[] args){
        System.out.println(max(23,6));
    }
}
**/


/**
                        {FIND MAX USING IF/ELSE : USING PROCEDURE}
 PROCEDURE max(a : INTEGER, b : INTEGER)
 DECLARE c : INTEGER
 IF a > b THEN
       c := a
 ELSE
       c := b
 END IF

 PRINT c

 END PROCEDURE

 CALL max(23,6)
 **/



public class Assignment6 {
static void max(int a, int b){
    int c;
    if(a > b){
        c = a;
    } else{
        c = b;
    }
    System.out.println(c);
}

public static void main(String[] args){
    max(23,6);
}
}
