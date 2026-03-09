package Selection.Array;
//DECLARE a: ARRAY[0:4] OF INTEGER
//DECLARE const, i: INTEGER
//
//const := 0
//
//FOR i := 0 TO 4
//READ a[i]
//END FOR
//
//FOR i := 0 TO 4
//        const := const + a[i]
//END FOR
//
//PRINT const
import java.util.*;
public class Assignment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int sum = 0;

        for(int i = 0; i < 5; i++){
            a[i] = sc.nextInt();
        }

        for(int i = 0; i < 5; i++){
            sum = sum + a[i];
        }
        System.out.println(sum);
    }
}
