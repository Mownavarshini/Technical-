package arrayproblems;

public class adamsnum {

	public static void main(String[] args) {
		int n=32;
		int rev=0;
		 int temp=n;
		 while(temp>0) {
		 rev=rev*10+temp% 10;//0*10+32%10=0+2=2
		 temp=temp/10;	//32/10=3

	}
	int square=n*n;
	int revsquare=rev*rev;
	int result=0;
	
	while(square>0) {
		result=result*10+square%10;
		square=square/10;
	}
	if(result==revsquare) 
		System.out.println("adams num");
	else 
		System.out.println("not adams");
	}
}
	
	 


