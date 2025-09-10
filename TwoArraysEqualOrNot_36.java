package arrays_chapter2;

public class TwoArraysEqualOrNot_36 {
	
	public static boolean isEquals(int[]a,int[]b)
	{
		if(a.length!=b.length)
		{
			return false;
		}
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=b[i])
			{
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4};
		int[]b= {1,2,3,4};
		if(isEquals(a,b))
		{
			System.out.println("both are equal");
		}
		else
		{
			System.out.println("both are not equal");
		}
	}

}
