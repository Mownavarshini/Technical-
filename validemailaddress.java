package string_programs;
import java.util.regex.*;
import java.util.*;
public class validemailaddress {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter email address:");
		String email=sc.nextLine();
		if(email.matches("[a-z0-9._+-]+@[a-zA-Z0-9.]+\\.[a-zA-z]{2,6}")){
			System.out.println("valid");
		}
		else {
			System.out.println("invalid");
		}

	}

}
