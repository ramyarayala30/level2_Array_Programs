package arrays_chapter2;

//Print the nth smallest element in a given array. 
public class Program_24 {
	
	public static int nthSmallest(int[]a,int n)
	{
		int nthSmallest=0;
		while(n!=0)
		{
			int smallest=a[0];
			int index=0;
			for(int i=1;i<a.length;i++)
			{
				if(a[i]<smallest)
				{
				smallest=a[i];
				index=i;
				}
			}
			nthSmallest=smallest;
			a[index]=Integer.MAX_VALUE;
			n--;
		}
		return nthSmallest;
	}
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6,7,8};
		int n=5;
	int nth=nthSmallest(a,n);
	System.out.println(nth);
	}

}