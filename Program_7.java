package arrays_chapter2;


//Calculate the multiplication of all even elements in an array.

public class Program_7 {
	
	public static int mul_even(int[]a)
	{
		int prod=1;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				prod=prod*a[i];
			}
			
		}
		return prod;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(mul_even(a));
	}

}
