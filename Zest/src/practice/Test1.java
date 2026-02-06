package practice;

public class Test1 {
	public static void main(String[] args) {
		int []arr={1,4,6,2,5,7,8};
		int smallest=arr[0];
		int secsmallest=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(smallest>arr[i])
			{
				secsmallest=smallest;
				smallest=arr[i];
			}
			else
			{
				if(secsmallest>arr[i]||smallest==secsmallest)
				{
					if(smallest!=arr[i])
					{
						secsmallest=arr[i];
					}
				}
			}
		}
		System.out.println("smallest:"+smallest);
		System.out.println("secsmallest:"+secsmallest);
		
	}

}
