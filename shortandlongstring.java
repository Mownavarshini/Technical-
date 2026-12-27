package hw;

public class shortandlongstring {
	
	    public static void main(String[] args) {
	        String a[]={"apple","hi","banana","orange"};
	        String max=a[0];
	        String min=a[0];

	        for(int i=0;i<a.length;i++) {
	            if(a[i].length()>max.length()) {
	                max=a[i];
	            }
	            if(a[i].length()<min.length()) {
	                min=a[i];
	            }
	        }
	        System.out.println("Longest: "+max);
	        System.out.println("Shortest: "+min);
	    }
	}


