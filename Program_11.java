package arrays_chapter2;

//Write a Java program to find the frequency of each element in an array.
public class Program_11 {
	
	public static void main(String[] args) {
		int[]a= {1,1,2,3,4,5,2,3,7,8,2};
		int visited=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			int count=1;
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
			if(a[i]!=visited)
			{
				System.out.println(a[i]+"------> "+count);
			}
			
		}
		}
	}

}
