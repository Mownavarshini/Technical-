package string_programs;

public class vowelstodolar {

	public static void main(String[] args) {
		String s="Hello";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a' ||ch=='i'||ch=='e'||ch=='o'||ch=='u') {
				result=result+"$";
				
			}
			else {
				result=result+ch;
			}
			System.out.println(result);
		}
	}

//method 2
String s="Java";
String result=s.replaceAll("[aeiouAEIOU", "$");
system.out.println(result);