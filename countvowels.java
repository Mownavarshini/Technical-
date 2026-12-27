package hw;

public class countvowels {
	
	    public static void main(String[] args) {
	        String a[]={"apple","banana","orange","mango"};
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i].matches("[aeiouAEIOU].*")) {
	                count++;
	            }
	        }
	        System.out.println(count);
	    }
	}


