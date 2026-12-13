import java.util.*;
import java.io.*;

public class Main {
    static long A, B, C;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        A = sc.nextLong();
        B = sc.nextLong();
        C = sc.nextLong();

        System.out.println(pow(B));
    }

    static long pow(long b) {
        if(b == 1)
            return A % C;

        long half = pow(b / 2);

        long result = (half * half) % C;

        if(b % 2 == 1)
            result = (result * A) % C;

        return result;
    }
}