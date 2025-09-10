package arrays_chapter2;

// Write a Java program to check if an array is a palindrome.
public class Program_31 {

	    public static boolean isPalindrome(int[] arr) {
	        int left = 0;
	        int right = arr.length - 1;

	        while (left < right) {
	            if (arr[left] != arr[right]) {
	                return false; 
	            }
	            left++;
	            right--;
	        }
	        return true;
	    }

	    public static void main(String[] args) {
	        int[] arr1 = {1, 2, 3, 2, 1};
	        int[] arr2 = {1, 2, 3, 4, 5};

	        System.out.println(isPalindrome(arr1)); // true
	        System.out.println(isPalindrome(arr2)); // false
	    }
	}

