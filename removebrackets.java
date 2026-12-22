package string_programs;

public class removebrackets {

	public static void main(String[] args) {
		String s="(A+B)+(C+D)";
		String result=s.replaceAll("[()]","");
		System.out.println(result);

	}

}
