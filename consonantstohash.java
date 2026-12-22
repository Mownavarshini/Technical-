package string_programs;

public class consonantstohash {
	public static void main(String[]args) {
	
	String s="Java";
	String result=s.replaceAll("[^aeiouAEIOU]", "#");
	System.out.println(result);

}
}
