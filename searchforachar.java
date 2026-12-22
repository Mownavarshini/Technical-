package string_programs;

public class searchforachar {

	public static void main(String[] args) {
		String s="hello";
		char ch='e';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				found=true;
				break;
			}
		}
			if (found==true) {
				System.out.println("char found");
			}
			else {
				System.out.println("not found");
			}
		}
		

	}

