package arrays_chapter2;

public class finding_pairs_35 {
	
	public static void finding_pairs(int[]a,int target)
	{
		boolean found=false;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]+a[j]==target)
				{
					System.out.println("("+a[i]+","+a[j]+")");
					found=true;
				}
			}
		}
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,0,2,5};
		int target=5;
		finding_pairs(a,target);
	}

}
