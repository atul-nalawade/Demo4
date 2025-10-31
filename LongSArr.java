/*Longest Subarray with Sum K (positive numbers)

Example:
Input: arr = [4, 1, 1, 1, 2, 3, 5], K=5
Output: 4 (subarray[1,1,1,2])
*/

public class LongSArr
{
	public static void main(String x[])
	{
		int a[]=new int[]{4, 1, 1, 1, 2, 3, 5};
		int k=5;
		int sum=0;
		for(int i=0;i<k;i++)
		{
			sum=sum+a[i];
		}
		System.out.printf(" sum is %d",sum);
	}
}

