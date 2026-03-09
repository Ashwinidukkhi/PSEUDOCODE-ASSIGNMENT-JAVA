package Selection.Array;
//{count how many values are even /odd in 3 by 3 matrix}
//DECLARE x : ARRAY[3][3] OF INTEGER
//DECLARE even : INTEGER
//DECLARE odd : INTEGER
//
//SET even := 0
//SET odd := 0
//
//FOR r := 0 TO 2
//FOR c := 0 TO 2
//READ x[r][c]
//END FOR
//END FOR
//
//FOR r := 0 TO 2
//FOR c := 0 TO 2
//IF x[r][c] MOD 2 = 0 THEN
//even := even + 1
//ELSE
//odd := odd + 1
//END IF
//END FOR
//END FOR
//
//PRINT even
//PRINT odd
import java.util.*;
public class Assignment6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    int[][] x=new int[3][3];
    int even;
    int odd;
    even=0;
    odd=0;
    for(int r=0;r<=2;r++){
        for(int c=0;c<=2;c++) {
            x[r][c] = sc.nextInt();
        }
        }
    for(int r=0;r<=2;r++){
        for(int c=0;c<=2;c++){
            if(x[r][c] %2==0) {
                even = even + 1;
            }
            else {
                odd = odd + 1;
            }
        }
    }
        System.out.println("even no :"+odd);
        System.out.println("odd no:"+even);
    }
}
