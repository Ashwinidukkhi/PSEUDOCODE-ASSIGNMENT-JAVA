package Selection.Array;
/**
                           {Adding element in 3d array}
DECLARE x:ARRAY[3][3] OF INTEGER
DECLARE y:ARRAY[3][3] OF INTEGER
DECLARE z:ARRAY[3][3] OF INTEGER
FOR r:=0 TO 3
  FOR c:=0 TO 3
       READ x[r][c]
       READ y[r][c]
  END FOR c
END FOR r
FOR r:=0 TO 3
   FOR c:=0 TO 3
      z[r][c]:=x[r][c]+y[r][c]
   END FOR c
END FOR r
FOR r:=0 TO 3
     FOR c:=0 TO 3
          PRINT z[r][c]
     END FOR
END FOR
**/

import java.util.*;
public class Assignment7 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in) ;
        int[][] x = new int[3][3];
        int[][] y = new int[3][3];
        int[][] z = new int[3][3];
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                System.out.print("Enter x[" + r + "][" + c + "] : ");
                x[r][c] = sc.nextInt();

                System.out.print("Enter y[" + r + "][" + c + "] : ");
                y[r][c] = sc.nextInt();
            }
        }
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                z[r][c] = x[r][c] + y[r][c];
            }
        }

        System.out.println("final matrix :");
        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                System.out.print(z[r][c] + " ");
            }
            System.out.println();
        }
    }
}
