package string_programs;
import java.util.regex.*;

public class regularexpressions_regex {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[A-Z]+");//+1 or more,* 0 or more
		Matcher m=p.matcher(s);//used to compare with already exist string
		if(m.find()) {
			System.out.println("number found:" +m.group());
			
		}
				
				
				

	}

}
