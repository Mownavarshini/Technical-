package hw;

public class failedmarks {
	
	    public static void main(String[] args) {
	        int a[]={50,20,30,90,60};
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i]<35) {
	                count++;
	            }
	        }
	        System.out.println(count);
	    }
	

}
