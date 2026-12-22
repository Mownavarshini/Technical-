package string_programs;

public class nonrepeatingvalues {

	public static void main(String[] args) {
		        String s="hello";
		        for(int i=0;i<s.length();i++) {
		            char ch=s.charAt(i);
		            if(s.indexOf(ch)==s.lastIndexOf(ch)) {
		                System.out.print(ch+" ");
		            }
		        }
		    }
		}

	


