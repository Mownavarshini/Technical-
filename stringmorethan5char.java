package hw;

public class stringmorethan5char {
	
	    public static void main(String[] args) {
	        String a[]={"apple","banana","hi","orange"};
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i].length()>5) {
	                count++;
	            }
	        }
	        System.out.println(count);
	    }
	}


