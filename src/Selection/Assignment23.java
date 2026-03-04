package Selection;
//            {SUM OF ALL DIGIT}

//DECLARE num ,a,b:INTEGER
//SET b:=0
//READ num
//  WHILE num>0
//      a:=num MOD 10
//      b:=b+a
//      num:=num/10
//END WHILE
//PRINT b


import java.util.*;
public class Assignment23 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num,a,b;
        b=0;
        num=sc.nextInt();
        while(num>0){
            a=num%10;
            b=b+a;
            num=num/10;
        }
        System.out.println("sum of all digit"+b);
         sc.close();
    } 
}
