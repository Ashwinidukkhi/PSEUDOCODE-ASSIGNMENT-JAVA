package Selection;
//             {TABLE PRINT USING:WHILE LOOP}

//   DECLARE    i=INTEGER
//   DECLARE num:INTEGER
//   SET i:=1
//   READ num
//      WHILE i<=10
//        PRINT num*i
//        INCREMENT
//   END WHILE


import java.util.*;
public class Assignment15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int i = 1;
        int num;

        System.out.print("Enter number: ");
        num = sc.nextInt();

        while (i <= 10) {
            System.out.println(num * i);
            i++;
        }

        sc.close();
    }
}
