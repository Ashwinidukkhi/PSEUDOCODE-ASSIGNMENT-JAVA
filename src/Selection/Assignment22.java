package Selection;
//            {Palindrome}

//DECLARE  num,a,b,n:INTEGER
//     SET b:=0
//     READ num
//     WHILE num>0
//         a:=num MOD 10
//         b:=b*10 + a
//         num:=num/10
//END WHILE
//     IF  b==n   THEN
//          PRINT  "Palindrome"
//ELSE
//           PRINT  "Not Palindrome"
//END IF


import java.util.*;
public class Assignment22 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num, a, b, n;
    b = 0;
        System.out.print("Enter : ");
        num = sc.nextInt();
        n=num;

        while (num > 0) {
        a = num % 10;
        b = b * 10 + a;
        num = num / 10;
    }

        if (b == n) {
        System.out.println("Palindrome");
    } else {
        System.out.println("Not Palindrome");
    }
    sc.close();
}
}
