package array;

public class Sortingof2dArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[][] = {{1, 4, 5, 0}, {7, 8}, {100, 10, 1000}};
		
		int rowSize = a.length;
		
		System.out.println("RowSize "+rowSize);
		
		for (int i=0; i<rowSize; i++) 
		{
			for (int j=0; j<a[i].length; j++) //3  3
			{
				
				for (int k=0; k<a[i].length-j-1; k++)  //0<3 T
				{
					
					if(a[i][k]>a[i][k+1]) //0 2   0 3 F
					{
						int temp = a[i][k];  //
						a[i][k]  = a[i][k+1]; // 
						a[i][k+1] = temp; //
					}
					
				}
				
			}
			
		}
		System.out.println("=============================");
		for (int i=0; i<rowSize; i++)
		{
			for (int j=0; j<a[i].length; j++)
			{
				
				System.out.println(a[i][j]);
			}
			System.out.println("=====================");
		}
		
		
		
	}

}
