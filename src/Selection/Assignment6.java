package Selection;

//DECLARE x:INTEGER
//   READ x
//IF x>=5 THEN
//   PRINT "x is greater than or equal to 5"
//END IF


import java.util.*;
public class Assignment6 {
    public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
          int x;
        x=sc.nextInt();
        if(x>=5){
            System.out.println("x is greater than equal to 5");
        }
   sc.close();
    }
}
