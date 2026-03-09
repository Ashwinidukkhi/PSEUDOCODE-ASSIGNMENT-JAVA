package Selection;
//DELCARE p,q,r:INTEGER
//SET q=30,p=10,r=20
//IF(r>(r+p))
//  q:=1
//ELSE
//    p:=p-2
//    r:=r-2
//ENDIF
//IF(r>(q+p)||1) THEN
//  q=(0^5)
//ELSE
//  p=p+2
//  r=p+2
//ENDIF
//PRINT p+q+r


public class Assignment35 {
    public static void main(String[] args) {
        int p, q, r;
        q = 30;
        p = 10;
        r = 20;
        if (r > (r + p)) {
            q = 1;
        } else {
            p = p - 2;
            r = r - 2;
        }
        if (true) {
            q = (0 ^ 5);
        } else {
            p = p + 2;
            r = p + 2;
        }
        System.out.println(p + q + r);
    }
}