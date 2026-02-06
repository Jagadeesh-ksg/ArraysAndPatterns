package practice;

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 5;
		int arr[][] = PTriangle(num);
		for (int i=0;i<arr.length;i++) {
			for(int j= 0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}
	public static int[][] PTriangle(int num) {
		int arr[][] = new int [num][];
		for (int i = 0;i< arr.length;i++) {
			
			arr[i]=new int[i+1];
			
			for (int j=0;j<arr[i].length;j++) {
				if (j==0 || i==j) {
					arr[i][j] = 1;
				}
				else {
					arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
				}
				
			}
			System.out.println();
		}
		return arr;
	}
}
