package arrayproblems;

public class digitswithspace {
	
	    public static void main(String[] args) {
	        int n = 1234;
	        int rev = 0;

	        while (n > 0) {
	            rev = rev * 10 + n % 10;
	            n = n / 10;
	        }

	        while (rev > 0) {
	            int digit = rev % 10;
	            System.out.print(digit + " ");
	            rev = rev / 10;
	        }
	    }
}  