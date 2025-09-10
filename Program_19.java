package arrays_chapter2;

//Sort only the even elements in a given array. 
import java.util.Arrays;

public class Program_19 {
	
	public static int[] sort_only_even(int[]a)
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j] && a[i]%2==0)
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}			
			}
		}
		return a;
	}
	
	public static void main(String[] args) {
		int[]a= {7,-1,-2,6,5,4,3,2,1};
		System.out.println(Arrays.toString(sort_only_even(a)));
	}

}
