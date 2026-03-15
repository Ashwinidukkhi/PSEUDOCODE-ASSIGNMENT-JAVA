package Selection.Array;
/**
                                 {  SUM OF  ALL ELEMENT OF ARRAY}
DECLARE x:ARRAY[2][2] OF INTEGER
DECLARE sum:INTEGER
sum:=0
FOR r:=0 TO 1
FOR c:=0 TO 1
   READ x[r][c]
END FOR c
END FOR r
FOR r:=0 TO 1
  FOR c:=0 TO 1
      SUM:=SUM+x[r][c]
  END FOR c
END FOR r
PRINT  sum
 **/
import java.util.*;
public class Assignment5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] x=new int[2][2];
        int sum;
        sum=0;
        for(int r=0;r<=1;r++){
            for(int c=0;c<=1;c++){
                x[r][c]=sc.nextInt();
            }
        }
        for(int r=0;r<=1;r++){
            for(int c=0;c<=1;c++){
                sum=sum+x[r][c];
            }
        }
        System.out.println("sum of array : "+sum);
    }
}
