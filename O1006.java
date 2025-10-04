import java.util.*;
import java.math.*;

public class O1006 {
    // Hàm tính b % a khi b rất lớn
    public static long mod(String b, long a) {
        long res = 0;
        for (int i = 0; i < b.length(); i++) {
            res = (res * 10 + (b.charAt(i) - '0')) % a;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t-- > 0) {
            long a = in.nextLong();   // a ≤ 10^12
            String b = in.next();     // b ≤ 10^250
            long b_mod_a = mod(b, a); // b % a
            System.out.println(BigInteger.valueOf(a).gcd(BigInteger.valueOf(b_mod_a)));
        }
    }
}
