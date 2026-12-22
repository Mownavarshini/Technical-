package string_programs;

public class stringcontainsonlynumbers {

	public static void main(String[] args) {
		String s="12345";
		if(s.matches("[a-zA-Z]")) {
			System.out.println("only alpahabets");
		}
		else {
			System.out.println("contains other characters");
		}

	}

}
