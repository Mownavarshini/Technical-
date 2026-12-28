package methods;

public class palindrome {
	

	

	    static boolean isPalindrome(int n) {
	        int temp=n;
	        int rev=0;

	        while(n>0) {
	            rev=rev*10+n%10;
	            n=n/10;
	        }
	        return temp==rev;
	    }

	    public static void main(String[] args) {
	        if(isPalindrome(121)) {
	            System.out.println("Palindrome");
	        }
	        else {
	            System.out.println("Not palindrome");
	        }
	    }
	}


