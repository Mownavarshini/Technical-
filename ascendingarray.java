package arrayproblems;

public class ascendingarray {

	public static void main(String[] args) {
		int arr[]= {50,20,40,20};
		for(int i=0;i<arr.length;i++) {
			for(int j=+1;j<arr.length;i++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					
				}
			}
		}
		System.out.println("ascending");
		for(int i =0; i<arr.length;i++) {
			System.out.println(arr[i]+ " ");
		}
		

	}

}
