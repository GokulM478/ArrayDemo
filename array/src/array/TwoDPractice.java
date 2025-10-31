package array;

public class TwoDPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int array[][] = {{1, 2, 3, 4}, 
			    {5, 6, 7, 8, 9}, 
				{10, 20, 30},
				{40, 59},
				{77, 66, 55, 33, 44}};
		
		int rowSize = array.length;
		
		System.out.println("RowSize of the Array"+rowSize);
		
		for (int i=0; i<rowSize;i++)
		{
			int columnSize = array[i].length;
			System.out.println("Column Size "+columnSize);
			for (int j=0; j<columnSize; j++)
			{
				System.out.print(array[i][j]);
			} 
			System.out.println();
		}
		
		System.out.println("===============================");
		
		for (int aa[]:array)
		{
			for (int bb:aa)
			{
				System.out.print(" "+bb+" ");
			}
			System.out.println();
		}
		

	}

}