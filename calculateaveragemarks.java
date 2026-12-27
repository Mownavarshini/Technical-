package hw;

public class calculateaveragemarks {
	
	    public static void main(String[] args) {
	        int a[]={50,80,30,90,60};
	        int sum=0;

	        for(int i=0;i<a.length;i++) {
	            sum=sum+a[i];
	        }
	        double avg=(double)sum/a.length;

	        System.out.println(avg);
	    }
	

}
