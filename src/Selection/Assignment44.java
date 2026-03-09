package Selection;
//INTEGER x,y
//SET x:=4,y:=8
//DO
//    PRINT x
//    x:=x+y+1
//WHILE x<15 LOOP
//END DO WHILE
//OPTION:14 26| 15 17|4 13 |4
public class Assignment44 {
    public static void main(String[] args) {
        int x,y;
        x=4;
        y=8;
        do{
            System.out.println(x);
            x=x+y+1;
        }
        while(x<15);
    }
}
