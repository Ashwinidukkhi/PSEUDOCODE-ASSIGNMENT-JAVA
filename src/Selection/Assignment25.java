package Selection;
//{ENTER A NUMBER AND A DIGIT}
//DECLARE num, a, d, cnt : INTEGER
//SET cnt := 0
//READ num
//READ d
//WHILE num > 0
//    a := num MOD 10
//IF a == d THEN
//    cnt := cnt + 1
//END IF
//    num := num / 10
//END WHILE
//    PRINT cnt
import java.util.*;
public class Assignment25 {
    public static void main(String[] args) {
        int num, a, d, cnt = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        num = sc.nextInt();
        System.out.print("Enter digit to count: ");
        d = sc.nextInt();
        while (num > 0) {
            a = num % 10;

            if (a == d) {
                cnt++;
            }
            num = num / 10;
        }
        System.out.println("Count = " + cnt);
    }
}