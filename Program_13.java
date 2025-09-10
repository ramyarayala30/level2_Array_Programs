package arrays_chapter2;


//Remove the most repeated even elements from an array. 


public class Program_13 {
	
	public static void main(String[]args)
	{
		int[]a= {1,2,3,1,2,3,4,5,6,6,2,1,2,4};
		int visited=Integer.MAX_VALUE;	
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]%2==0 && a[i]!=visited && a[i]==a[j])
				{
					a[j]=visited;
					count++;
				}
			}
			if(count>=1 && a[i]!=0)
			{
				System.out.println(a[i]);
			}
		}
	}
}
