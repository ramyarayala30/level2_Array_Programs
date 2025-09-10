package arrays_chapter2;

//Calculate the sum of all prime numbers in a given array.
public class Program_5 {
	
	public static int sumOfPrimes(int[]a)
	{
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			int count=0;
			for(int j=2;j<a[i];j++)
			{
				if(a[i]%j==0)
				{
					count++;
				}
			}
			if(count==0 && a[i]!=1)
			{
				sum=sum+a[i];
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6,7,8,9};
		System.out.println(sumOfPrimes(a));
	}
	

}
