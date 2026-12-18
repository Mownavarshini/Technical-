package arrayproblems;

public class phonenum {
	    public static void main(String[] args) {
	        String n = "9876543210";

	        System.out.println(
	            n.substring(0, 3) + "-" +
	            n.substring(3, 6) + "-" +
	            n.substring(6)
	        );
	    }
	}

