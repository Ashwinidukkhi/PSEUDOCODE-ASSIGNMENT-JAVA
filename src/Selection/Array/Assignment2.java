package Selection.Array;
/**
                                    { MAXIMUM VALUE FIND}
DECLARE a :ARRAY [10] OF INTEGER
DECLARE min :INTEGER
FOR i:=0 TO 9
   READ a[i]
END min :=a[0]
SET min :=a[0]
FOR i:= TO 9
 IF a[i]<min THEN
      min :=a[i]
 END IF
END FOR
END FOR
**/
import java.util.*;
public class Assignment2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int min;
        int[] a= new int[10];
        for(int i=0;i<=9;i++){
            a[i]=sc.nextInt();
        }
        min=a[0];
        for(int i=0;i<=9;i++){
            if(a[i]<min)
            {
                min =a[i];
            }
        }
        System.out.println("min value of array"+min);
    }

}
