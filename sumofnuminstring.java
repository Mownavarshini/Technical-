package string_programs;

public class sumofnuminstring {

	public static void main(String[] args) {	
		String s="ab12m45";
		String a[]=s.replaceAll("[^0-9]+"," ").trim().split(" ");
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+Integer.parseInt(a[i]);
		}
		System.out.println(sum);

	}

}
