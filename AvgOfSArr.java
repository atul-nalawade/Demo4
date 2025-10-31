/*3.Average of All Subarrays of Size K

Example:
Input: arr = [1, 3, 2, 6, -1, 4, 1, 8, 2], K=5
Output: [2.2, 2.8, 2.4, 3.6, 2.8]

*/

// change in counter variable
import java.util.*;
public class AvgOfSArr
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		int a[]=new int[]{1, 3, 2, 6, -1, 4, 1, 8, 2};
		int k=5;
		int sum=0;
		float avg;      
		for(int i=0;i<k;i++)
		{
			sum=sum+a[i];
		} 
		System.out.println("Average of all sub array of size k=5 is:");
		avg=(float)sum/k;
		System.out.printf("%d----%f\t",sum,avg);
		for(int i=k;i<a.length;i++)
		{
			sum=sum+a[i]-a[i-k];
			avg=(float)sum/k;
			System.out.printf("\n%d----%f\t",sum,avg);
		}
	}
}
