package Selection;

//DECLARE uid,pass:STRING
//READ  uid
//READ  pass
//IF uid ="TIT" THEN
//       IF pass="TIT" THEN
//               PRINT "welcome"
//       ELSE
//               PRINT "Invalid Password"
//       END IF
//ELSE
//       PRINT "Invalid"
//END IF


import java.util.*;
public class Assignment8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String uid;
        String pass;
        uid=sc.nextLine();
        pass=sc.nextLine();
        if(uid.equals("TIT")){
            if (pass.equals("TIT")) {
                System.out.println("welcome");
            } else {
                System.out.println("Invalid Password");
            }
        }
        else{
                System.out.println("invalid");
            }
            sc.close();
        }
    }

