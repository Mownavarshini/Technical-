package hw;

public class tofindduplicate {
	
	    public static void main(String[] args) {
	        String a[]={"apple","mango","apple","mango"};

	        for(int i=0;i<a.length;i++) {
	            for(int j=i+1;j<a.length;j++) {
	                if(a[i].equals(a[j])) {
	                    System.out.println(a[i]);
	                    break;
	                }
	            }
	        }
	    }
	

}
