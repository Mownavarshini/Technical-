package string_programs;

public class firstandlastlettercapital {

	public static void main(String[] args) {
		        String s="hello world";
		        String a[]=s.split(" ");
		        for(int i=0;i<a.length;i++) {
		            char ch[]=a[i].toCharArray();
		            ch[0]=Character.toUpperCase(ch[0]);
		            ch[ch.length-1]=Character.toUpperCase(ch[ch.length-1]);
		            System.out.print(new String(ch)+" ");
		        }
		    }
		

	}


