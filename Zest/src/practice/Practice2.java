package practice;

public class Practice2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int arr[] = {1,6,89,34,12,40,36,80,50,6,4,67};
//		int small = arr[0];
//		int sec = arr[0];
//		for (int i=0;i<arr.length;i++) {
//			if (arr[i] < small) {
//				sec = small;
//				small = arr[i];
//			}
//			else if ((arr[i]<sec && arr[i]>small)|| small == sec ) {
//				sec = arr[i];
//			}
//		}
//		System.out.println("small : "+ small);
//		System.out.println("sec : "+ sec);
		
//		
//		for (int i =1; i<arr.length-2;i+=4) {
//			if (i%2!=0) {
//				int temp = arr[i];
//				arr[i] = arr[i+2];
//				arr[i+2]= temp;
//				
//			}
//			
//		}
//		for (int j= 0;j< arr.length;j++) {
//			System.out.print(arr[j]+" ");
//		}
//		
//
//	
		
		String str = "Hello world";
//		StringBuilder sb = new StringBuilder(str);
//		sb.reverse();
//		String res = new String(sb);
//		System.out.println(res);
		
		String res = "";
		for (int i=str.length()-1 ; i>=0; i--) {
			res += str.charAt(i);
		}
		System.out.println(res);
		
	}

}
