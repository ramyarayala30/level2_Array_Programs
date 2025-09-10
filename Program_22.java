package arrays_chapter2;


//Print the second largest element in an array.
public class Program_22 {
	
	public static int nthLargest(int[]a,int n)
	{
			int nthlargest=0;
			while(n!=0)
			{
				int largest=Integer.MIN_VALUE;
				int index=0;
				for(int i=0;i<a.length;i++)
				{
					if(a[i]>largest)
					{
						largest=a[i];
						index=i;
					}
				}
				nthlargest=largest;
				a[index]=Integer.MIN_VALUE;
				n--;
			}
			return nthlargest;
	}
    public static void main(String[] args) {
    	
    	int[]a= {1,2,3,5};
    	int n=2;
    	System.out.println(nthLargest(a,n));
		
	}
}


