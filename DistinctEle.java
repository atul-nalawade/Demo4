/*5.Count Distinct Elements in Every Window of Size K

Example:
Input: arr = [1, 2, 1, 3, 4, 2, 3], K=4
Output: [3, 4, 4, 3]
*/

public class DistinctEle
{
	public static void main(String x[])
	{
		int a[]=new int[]{1, 2, 1, 3, 4, 2, 3};
		int k=4;
		int count=0;
		for(int i=0,j=1;i<k;i++,j++)
		{
			if(a[i]==a[j])  
			{ 
				//j++;
			}
			count++;  
		}
		System.out.println(count);      	
		
	}
}

