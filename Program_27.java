package arrays_chapter2;

//Calculate the multiplication of the largest and smallest elements in an array. 

public class Program_27 {
	
	public static int largest(int[]a)
	{
		int largest=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>largest)
			{
				largest=a[i];
			}
		}
		return largest;
	}
	public static int smallest(int[]a)
	{
		int smallest=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<smallest)
			{
				smallest=a[i];
			}
		}
		return smallest;
	}
	public static int prod(int[]a)
	{
		int largest=largest(a);
		int smallest=smallest(a);
		return largest*smallest;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4};
		System.out.println(prod(a));
	}

}
