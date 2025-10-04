import java.io.*;
import java.util.*;

public class O2001 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(new File("DATA.in"));
        while(in.hasNextLine()) {
            System.out.println(in.nextLine());
        }
        in.close();
    }
}
