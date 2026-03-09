package Selection;
//DATE:7/3/26
//INTEGER a,b,c
//SET b=4,c=5
//FOR EACH a FROM 2 TO 4 LOOP
//    PRINT c
//    b:=b-1
//    c:=c+b
//NEXT FOR
//OPTION: 5,8,10|1,3,6|8,9,10|3,6,9

public class Assignment40 {
    public static void main(String[] args) {
    int a,b,c;
    b=4;
    c=5;
    for(a=2;a<=4;a++){
        System.out.println(c);
        b=b-1;
        c=c+b;
    }
    }
}

