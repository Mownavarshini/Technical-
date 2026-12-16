package digitextractionprogram;

public class sumofdigitsrev {

	public static void main(String[] args) {
		int n=12345;
		int rev=0;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			rev=rev*10+digit;
			sum=sum+digit;
			n=n/10;
			
		}
        System.out.println(rev);
	}

}
