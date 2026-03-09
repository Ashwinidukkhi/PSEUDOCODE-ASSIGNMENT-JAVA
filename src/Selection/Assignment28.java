package Selection;
//INTEGER x, y, z
//SET x := 10, z := 3, y := 6
//
//IF (x > y)
//x := 2 * y
//        ELSE
//y := x / 2
//END IF
//
//IF (z > y)
//z := 2 * y
//        ELSE
//y := z / 2
//END IF
//
//PRINT x + y + z

public class Assignment28 {
    public static void main(String[] args) {
        int x, y, z;

        x = 10;
        z = 3;
        y = 6;

        if (x > y) {
            x = 2 * y;
        } else {
            y = x / 2;
        }

        if (z > y) {
            z = 2 * y;
        } else {
            y = z / 2;
        }

        System.out.println(x + y + z);
    }
}