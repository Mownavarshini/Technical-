package string_programs;

public class removeallcharexceptalphabets {

	public static void main(String[] args) {
		String s="Hello@123";
		String result=s.replaceAll("[^a-zA-Z]","");
		System.out.println(result);

	}

}
