package arrays_chapter2;

//Print the largest even element in a given array. 

public class Program_25 {
	
	public static int largesteven(int[]a)
	{
		int largesteven=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				largesteven=a[i];
			}
		}
		return largesteven;
	}
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6};
		System.out.println(largesteven(a));
	}

}
