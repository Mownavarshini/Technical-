package hw;

public class sechighestmark {
	
	    public static void main(String[] args) {
	        int a[]={50,80,30,90,60};
	        int max=0;
	        int second=-1;

	        for(int i=0;i<a.length;i++) {
	            if(a[i]>max) {
	                second=max;
	                max=a[i];
	            }
	            else if(a[i]>second && a[i]!=max) {
	                second=a[i];
	            }
	        }
	        System.out.println(second);
	    }
	

}
