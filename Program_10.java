package arrays_chapter2;

//Calculate the average value of all elements in a given array

public class Program_10 {
	
	public static int average(int[]a)
	{
		int avg=0;
		int count=0;
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
			count++;
		}
		avg=sum/count;
		return avg;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6};
		System.out.println(average(a));
	}

}
