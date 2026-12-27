package hw;

public class markabove50 {
	
	    public static void main(String[] args) {
	        int a[]={50,80,30,90,60};
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i]>50) {
	                count++;
	            }
	        }
	        System.out.println(count);
	    }
	

}
