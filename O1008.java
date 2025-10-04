import java.util.*;

public class O1008 {
    public static void main(String[] args) {
        Scanner nc = new Scanner(System.in);
        String s = nc.nextLine();
        System.out.println(s.chars().distinct().count());
    }
}