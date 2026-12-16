package Program;
import java.util.Scanner;

public class oddreven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String a = (n % 2 == 0) ? "Even" : "Odd";
        System.out.println(a);
    }
}
