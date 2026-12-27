package hw;

public class percentageabove75 {
	
	    public static void main(String[] args) {
	        int a[]={50,80,30,90,60};
	        int count=0;

	        for(int i=0;i<a.length;i++) {
	            if(a[i]>75) {
	                count++;
	            }
	        }
	        double per=count*100.0/a.length;

	        System.out.println(per+"%");
	    }
	

}
