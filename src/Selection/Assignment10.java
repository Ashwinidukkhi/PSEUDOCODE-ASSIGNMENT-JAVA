package Selection;
//        {PASSWORD CHECK}

//DECLARE uid,pass :STRING
//READ uid
//READ pass
//IF uid =="TIT" AND pass =="TIT" THEN
//          PRINT  "welcome"
//ELSE
//          PRINT "Invalid uid/password"
//END IF


import java.util.*;
public class Assignment10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String uid;
        String pass;
        uid = sc.nextLine();
        pass = sc.nextLine();
        if (uid.equals("TIT") && pass.equals("TIT")) {
            System.out.println("welcome");
        } else {
            System.out.println("invalid uid/password");
        }
        sc.close();
    }
}
