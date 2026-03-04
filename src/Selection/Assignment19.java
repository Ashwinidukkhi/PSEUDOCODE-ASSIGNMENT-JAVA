package Selection;

//DECLARE a,b,c:INTEGER
//SET a:=8
//SET b:=6
//SET c:=4
//IF  (a>b)    THEN
//   a:=b
//ELSE
//    b:=a
//END IF
//IF  (c>b) THEN
//        c:=b
//ELSE
//        b:=c
//END IF
//    PRINT a+b+c

public class Assignment19 {
    public static void main(String[] args) {
        int a, b, c;

        a = 8;
        b = 6;
        c = 4;

        if (a > b) {
            a = b;
        } else {
            b = a;
        }
        if (c > b) {
            c = b;
        } else {
            b = c;
        }

        System.out.println(a + b + c);
    }
}