package hw;

public class searchforparticularstring {
	
	    public static void main(String[] args) {
	        String a[]={"apple","mango","banana"};
	        String s="mango";
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i].equals(s)) {
	                count++;
	            }
	        }
	        if(count>0) {
	            System.out.println("Found");
	        }
	        else {
	            System.out.println("Not found");
	        }
	    }
	

}
