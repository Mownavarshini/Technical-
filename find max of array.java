package arrayproblems;

public class findmaxofarray {

	public static void main(String[] args) {
		int arr[]= {10,40,50,80,70};
		int max=arr[0];
		for(int i=1; i<arr.length; i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}

	}

}
