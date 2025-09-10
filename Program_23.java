package arrays_chapter2;


//Print the nth largest element in a given array. 
public class Program_23 {
	
	public static int nthLargest(int[]a,int n)
	{
		int nthLargest=0;
		while(n!=0)
		{
			int largest=a[0];
			int index=0;
			for(int i=1;i<a.length;i++)
			{
				if(a[i]>largest)
				{
				largest=a[i];
				index=i;
				}
			}
			nthLargest=largest;
			a[index]=Integer.MIN_VALUE;
			n--;
			
		}
		return nthLargest;
	}
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6,7,8};
		int n=5;
	int nth=nthLargest(a,n);
	System.out.println(nth);
	}

}
