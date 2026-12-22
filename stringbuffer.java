package string_programs;

public class stringbuffer {
//class used to modify the string
	public static void main(String[] args) {
		StringBuffer a=new StringBuffer("Java");//string is used to modify without creating new obj
		a.append("programming");
		a.insert(4,"Language" );
		System.out.println(a);

	}

}
