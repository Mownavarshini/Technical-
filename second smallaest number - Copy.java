package arrayproblems;

public class secsmallestnum {
	public class SecondSmallest {
	    public static void main(String[] args) {
	        int[] a = {10, 5, 30, 2, 15};

	        int small = a[0];
	        int second = a[0];

	        for (int i = 0; i < a.length; i++) {
	            if (a[i] < small) {
	                second = small;
	                small = a[i];
	            }
	            else if (a[i] > small && 
	                    (a[i] < second || second == small)) {
	                second = a[i];
	            }
	        }

	        System.out.println(second);
	    }
	}
}    

