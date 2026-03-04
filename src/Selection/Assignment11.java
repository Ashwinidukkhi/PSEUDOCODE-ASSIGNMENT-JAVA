package Selection;

//DECLARE  x:INTEGER
//READ x
//CASE OF x
//    1:PRINT "One"
//    2:PRINT "Two"
//    3:PRINT "Three"
//    4:PRINT "Four"
//OTHERWISE
//     1:PRINT "wrong"
//END CASE


import java.util.*;
public class Assignment11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x;
        x=sc.nextInt();
        switch(x){
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("true");
                break;
            default:
                System.out.println("wrong");
        }
        sc.close();
    }
}

