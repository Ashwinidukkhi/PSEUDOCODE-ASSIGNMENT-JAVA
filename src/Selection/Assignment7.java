package Selection;
//            {EVEN ODD FIND}

//DECLARE x:INTEGER
//READ x
//IF  x MOD 2 ==0 THEN
//       PRINT "no is even"
//ELSE
//       PRINT "no is odd"
//END IF


import java.util.*;
public class Assignment7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x;
        x=sc.nextInt();
        if (x%2==0){
            System.out.println("no. is even");
        }else{
            System.out.println("no. is odd");
        }
        sc.close();
    }
}
