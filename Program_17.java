package arrays_chapter2;

//Calculate the sum of duplicate elements in a given array. 

public class Program_17 {
	
	public static int sum_of_duplicates(int[]a)
	{
		int sum=0;
		int visited=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			if(a[i]!=visited)
			{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					a[j]=visited;
					count++;
				}
			}
			}
			if(count>0 && a[i]!=visited)
			{
				sum=sum+a[i];
			}
		}
		return sum;
	}
	
	public static void main(String[] args) {
		int[]a= {1,1,2,2,3,4,1,5,5};
		System.out.println(sum_of_duplicates(a));
	}

}
