package Selection;//p,q,r:INTEGER
//SET p=6,q=3,r=5
//q=1+r
//q=5+q
//IF(5<r or (p+r)>(r-p))
//   p=(9&7)+pp
//    q=5+qq
//END IF
//PRINT(p+q+r)

public class Assignment39 {
    public static void main(String[] args) {
        int p, q, r;
        p = 6;
        q = 3;
        r = 5;
        q = 1 + r;
        q = 5 + q;
        if (5 < r || (p + r) > (r - p)) {
            p = (9 & 7) + p;
            q = 5 + q;
        }
        System.out.println(p + q + r);
    }
    }
