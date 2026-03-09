package Selection;
//INTEGER a,b,c,d,e
//SET a := 50, b := 3, c := 3, e := 0
//
//WHILE (c > 0)
//d := a MOD b
//e := e + d + a
//c := c - 1
//END WHILE
//
//PRINT e

public class Assignment30 {
    public static void main(String[] args) {
        int a, b, c, d, e;

        a = 50;
        b = 3;
        c = 3;
        e = 0;

        while (c > 0) {
            d = a % b;
            e = e + d + a;
            c = c - 1;
        }

        System.out.println(e);
    }
}