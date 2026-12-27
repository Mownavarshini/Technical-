package hw;

public class countvowelsending {
	
	    public static void main(String[] args) {
	        String a[]={"apple","banana","mango","orange"};
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i].endsWith("e")) {
	                count++;
	            }
	        }
	        System.out.println(count);
	    }
	}


