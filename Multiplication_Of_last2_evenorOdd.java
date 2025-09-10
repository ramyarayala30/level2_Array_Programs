package arrays_chapter2;

public class Multiplication_Of_last2_evenorOdd {
	
	public static boolean  Mul_last2(int[]a)
	{
		int prod=1;
		for(int i=a.length-1;i>=a.length-2;i--)
		{
			prod=prod*a[i];
		}
		if(prod%2==0)
		{
			return true;
		}
		return false;	
	}
	public static void main(String[] args) {
		
		int[]a= {1,2,3,4,5,6};
		if(Mul_last2(a))
		{
			System.out.println("even");
		}
		else
		{
			System.out.println("odd");
		}
	}

}
