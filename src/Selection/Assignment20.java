package Selection;
//                     {FACTORIAL}

//DECLARE i,num,fact:INTEGER
//READ num
//SET fact:=1
//SET i=num
//WHILE i>0
//      fact:=fact*i
//      DECREMENT
//END WHILE
//PRINT fact


import java.util.*;
public class Assignment20 {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int i,num,fact;
    num=sc.nextInt();
    fact=1;
    i=num;
    while(i>0){
        fact=fact*i;
        i--;
    }
        System.out.println("factorial of: "+fact);
        sc.close();
    }
}

