package string_programs;

public class toggleeachcahrinstring {

	public static void main(String[] args) {
		String s="Hello";
		String a="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
		if(Character.isUpperCase(ch)) {
			a=a+Character.toLowerCase(ch);
		}
		else {
			a=a+Character.toUpperCase(ch);
				
			}
		}
		System.out.println(a);
		}
	
		

	}

