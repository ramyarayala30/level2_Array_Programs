package arrays_chapter2;

//Calculate the sum of the first and last elements in an array

public class Program_3 {
	
	public static int FirstAndLast(int[]a)
	{
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=a[0]+a[a.length-1];
		}
		return sum;
	}
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(FirstAndLast(a));
	}

}
