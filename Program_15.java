package arrays_chapter2;

// Print duplicate elements at even indices in an array. 

public class Program_15 {
	
	public static void duplicate(int[]a)
	{
		int visited=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			for(int j=i+1;j<a.length;j++)
			{
				if(i%2==0 && a[i]==a[j] && a[i]!=visited)
				{
					a[j]=visited;
					count++;
				}
			}
			if(count>=1 && a[i]!=visited)
			{
				System.out.println(a[i]);
			}
		}

	}
	
	public static void main(String[] args) {
		
		int []a= {1,2,3,12,2,3,4,5,6,7,8,2};
		duplicate(a);	
	}

}
