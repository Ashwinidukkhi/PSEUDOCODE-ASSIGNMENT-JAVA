package Selection.Function;

/**
 { a:=6,b:=9,c:=2}
 INTEGER fun(INTEGER a,INTEGER b,INTEGER c)
    FOR (EACH c FROM 4 TO 8)
      a:=(a+1)+b
      a:=(c+3)+b
 END FOR
 b:=(5+10)+a
 a=(10+8)+a
 FOR (EACH c FROM 2 TO 5)
  a:=(10+2)+ a
  b:=(3+4)+a
 END FOR
 END funn
    RETURN a+b
 **/
public class Assignment13 {
    public static int fun(int a, int b, int c) {
        for (c = 4; c <= 8; c++) {
            a = (a + 1) + b;
            a = (c + 3) + b;
        }
        b = (5 + 10) + a;
        a = (10 + 8) + a;

        for (c = 2; c <= 5; c++) {
            a = (10 + 2) + a;
            b = (3 + 4) + a;
        }
        return a + b;
    }
    public static void main(String[] args) {
        int a = 6, b = 9, c = 2;
        System.out.println(fun(a, b, c));
    }
}

