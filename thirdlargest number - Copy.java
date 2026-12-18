package arrayproblems;

public class thirdlargestnum {
	
	    public static void main(String[] args) {
	        int[] a = {10, 50, 20, 40, 30};

	        int first = Integer.MIN_VALUE;
	        int second = Integer.MIN_VALUE;
	        int third = Integer.MIN_VALUE;

	        for (int i = 0; i < a.length; i++) {
	            if (a[i] > first) {
	                third = second;
	                second = first;
	                first = a[i];
	            }
	            else if (a[i] > second && a[i] != first) {
	                third = second;
	                second = a[i];
	            }
	            else if (a[i] > third &&
	                     a[i] != first && a[i] != second) {
	                third = a[i];
	            }
	        }

	        System.out.println(third);
	    }
	}


