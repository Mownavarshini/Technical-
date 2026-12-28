package oops;

public class constructoroverloading_1 {


	    static class Box {
	        int length;
	        int breadth;
	        int height;

	        Box() {
	            length=1;
	            breadth=1;
	            height=1;
	        }

	        Box(int a) {
	            length=a;
	            breadth=a;
	            height=a;
	        }

	        Box(int l,int b,int h) {
	            length=l;
	            breadth=b;
	            height=h;
	        }

	        void volume() {
	            System.out.println(length*breadth*height);
	        }
	    }

	    public static void main(String[] args) {
	        Box b1=new Box();
	        Box b2=new Box(3);
	        Box b3=new Box(2,3,4);

	        b1.volume();
	        b2.volume();
	        b3.volume();
	    }
	

}
