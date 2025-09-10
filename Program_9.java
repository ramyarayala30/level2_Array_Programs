package arrays_chapter2;

//Calculate the multiplication of all prime numbers in a given array.

public class Program_9 {
	
	public static int mul_prime(int[]a)
	{
		int prod=1;
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			for(int j=2;j<a[i];j++)
			{
				if(a[i]%j==0)
				{
					count++;
					break;
				}
			}
			if(count==0 && a[i]!=1)
			{
				prod=prod*a[i];
			}
		}
		return prod;
	}
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6};
		System.out.println(mul_prime(a));
	}

}
