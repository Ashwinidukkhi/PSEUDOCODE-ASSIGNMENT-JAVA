package Selection.Function;

/**
 INTEGER funn(INTEGER a,INTEGER b,INTEGER c):INTEGER
    IF ((c & a) < a && ( a^b) < b)
        c:=(a^2) + b
    END IF
        RETURN a+b+c
 END funn
 PRINT CALL fun
 */

public class Assignment14 {
    public static int funn(int a, int b, int c) {
        if ((c & a) < a && (a ^ b) < b) {
            c = (a ^ 2) + b;
        }
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(funn(5, 5, 5));
    }
}