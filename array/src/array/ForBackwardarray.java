package array;

public class ForBackwardarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {7,6,5,4,3};//You created an array a with 5 elements
		
		int size = a.length-1; //a.length = 5 , a.length - 1 = 4
		
		for(int i=size;i>=0;i--) //A for loop starting from i = 4 down to i = 0.
		{
			System.out.println(a[i]); //When i = 4 → a[4] = 3 → prints 3
			                          //When i = 3 → a[3] = 4 → prints 4
			                          //When i = 2 → a[2] = 5 → prints 5
			                          //When i = 1 → a[1] = 6 → prints 6
			                          //When i = 0 → a[0] = 7 → prints 7
		}
			}
		}