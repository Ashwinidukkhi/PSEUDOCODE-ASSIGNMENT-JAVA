package Selection;
//INTEGER a, b, c
//SET a := 7, b := 10, c := 9
//
//FOR c := 3 TO 4
//a := b
//IF ((b - a + c) < (c + b)) THEN
//        CONTINUE
//ELSE
//        BREAK
//END IF
//a := (5 + 6) ^ c
//END FOR
//
//PRINT a + b


public class Assignment34 {
    public static void main(String[] args) {
        int a = 7, b = 10, c = 9;

        for (c = 3; c <= 4; c++) {
            a = b;

            if ((b - a + c) < (c + b)) {
                continue;
            } else {
                break;
            }

        }

        System.out.println(a + b);
    }
}