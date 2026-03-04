package Selection;
//     {REVERSE}

//DECLARE num,a,b:INTEGER
//SET b:=0
//READ num
//WHILE num>0
//      a:=num MOD 10
//      B:=b*10+a
//      num:=num/10
//END WHILE
//      PRINT b


import java.util.*;
public class Assignment21 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num,a,b;
        b=0;
        num=sc.nextInt();
        while(num>0){
            a=num%10;
            b=b*10 + a;
            num=num/10;
        }
        System.out.println("reverse number: "+b);
        sc.close();
    }
}
