package arrays_chapter2;

import java.util.Arrays;

public class ArrayRotation_31 {
//left rotation
		public static void main(String[]args)
		{
		int[] arr= {1,2,3,4,5,6,7};
		int k=5;
		for(int i=1;i<=k;i++)
		{
			int temp=arr[arr.length-1];
			for(int j=arr.length-2;j>=0;j--)
			{
				arr[j+1]=arr[j];
			}
			
			arr[0]=temp;		
		}
		System.out.println(Arrays.toString(arr));

		}
	}
//RIGHT ROTATION
		/*int[] arr= {1,2,3,4,5};
		int k=2;
		for(int i=1;i<=k;i++)
		{
			int temp=arr[0];
			for(int j=1;j<arr.length;j++)
			{
				arr[j-1]=arr[j];
			}
			arr[arr.length-1]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}
	} */
