package arrays_chapter2;

//Calculate the multiplication of all elements in an array.

public class Program_6 {
	
	public static int multiplication(int[]a)
	{
		int prod=1;
		for(int i=0;i<a.length;i++)
		{
			prod=prod*a[i];
		}
		return prod;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		System.out.println(multiplication(a));
	}

}
