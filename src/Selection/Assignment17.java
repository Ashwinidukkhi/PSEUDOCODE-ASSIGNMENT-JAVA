package Selection;
//            {SERIES SUM}

//DECLARE num :INTEGER
//DECLARE sum :INTEGER
//SET sum :=0
//READ num
//FOR i:=1 TO num
//      sum:=sum+i
//END  FOR
//PRINT sum


import java.util.*;
public class Assignment17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        int sum = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            sum = sum + i;
        }

        System.out.println("Sum = " + sum);

        sc.close();
    }

}
