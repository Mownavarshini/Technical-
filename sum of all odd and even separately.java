package digitextractionprogram;

public class sumofoddevenseparately {
	
	    public static void main(String[] args) {
	        int n = 10;
	        int even = 0;
	        int odd = 0;

	        for (int i = 1; i <= n; i++) {
	            if (i % 2 == 0) {
	                even = even + i;
	            } else {
	                odd = odd + i;
	            }
	        }

	        System.out.println("Sum of Even = " + even);
	        System.out.println("Sum of Odd = " + odd);
	    }
	}


