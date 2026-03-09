package Selection;
//INTEGER p, q, r
//SET p := 0, q := 2, r := 9
//
//r := 7 + p
//q := q + r
//
//FOR r := 4 TO 7
//p := (p + q) & q
//IF ((p + q) < (r - p) OR 8 < p) THEN
//p := (p + 2) + q
//        BREAK
//END IF
//END FOR
//
//PRINT p + q

public class Assignment32 {
    public static void main(String[] args) {
        int p, q, r;

        p = 0;
        q = 2;
        r = 9;

        r = 7 + p;
        q = q + r;

        for (r = 4; r <= 7; r++) {

            p = (p + q) & q;

            if ((p + q) < (r - p) || 8 < p) {
                p = (p + 2) + q;
                break;
            }
        }

        System.out.println(p + q);
    }
}
