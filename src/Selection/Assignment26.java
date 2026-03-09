package Selection;
//{ ARMSTRONG NUMBER}

//DECLARE num, a, b, n : INTEGER
//SET b := 0
//READ num
//n := num
//
//WHILE num > 0
//a := num MOD 10
//b := b + a*a*a
//num := num / 10
//END WHILE
import java.util.*;
public class Assignment26 {
    public static void main(String[] args) {
        int num, a, b, n;
        b=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        num = sc.nextInt();
        n = num;
        while (num > 0) {
            a = num % 10;
            b = b + a * a * a;
            num = num / 10;
        }
        System.out.println("Sum of cubes = " + b);
    }
}

