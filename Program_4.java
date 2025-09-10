package arrays_chapter2;

//Calculate the sum of the last two elements in an array.
public class Program_4 {
	
	public static int Last_two(int[]a)
	{
		int sum=0;
		for(int i=a.length-1;i>=a.length-2;i--)
		{
			sum=sum+a[i];
			
		}
		return sum;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(Last_two(a));
	}

}
