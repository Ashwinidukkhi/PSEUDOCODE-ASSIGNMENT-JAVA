package Selection;
//INTEGER value,n
// SET  value:=32,n:=1
//WHILE value GREATER THAN OR EQUAL TO n LOOP
//    value <-value >>1
//END LOOP
//    PRINT LOOP
//OPTION:16|32|64|0


public class Assignment43 {
    public static void main(String[] args) {
        int value,n;
        value=32;
        n=1;
        while(value>=n) {
            value = value >> 1;
        }
            System.out.println(value);
        }
    }

