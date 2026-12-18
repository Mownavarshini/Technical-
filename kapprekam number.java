package arrayproblems;

public class kaprekarnum {

	public static void main(String[] args) {
		int n=45;
		int temp=n;
		int square=n*n;
		int divisor=1;
		while(temp>0) {
			divisor=divisor*10;//1*10=10 sec iteration=10*10
			temp=temp/10;//45/10=4 ,4/10=0 apo false
		}	
			int left=square/divisor;
			int right=square%divisor;
			if(left+right==n) 
				System.out.println("kaprekar");
			else
				System.out.println("not kaprekar");
			
		}
		
		

	}


