package hw;

public class highestandlowestmarks {

	    public static void main(String[] args) {
	        int a[]={50,80,30,90,60};
	        int max=a[0];
	        int min=a[0];

	        for(int i=0;i<a.length;i++) {
	            if(a[i]>max) {
	                max=a[i];
	            }
	            if(a[i]<min) {
	                min=a[i];
	            }
	        }
	        System.out.println("Highest: "+max);
	        System.out.println("Lowest: "+min);
	    }
	

}
