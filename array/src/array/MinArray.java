package array;

public class MinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[][]= {{8,2,3,2},{34,43,12,6},{34,22,89,47},{88,33,76,43}};
		int rowSize = array.length;
		int min = array[0][0];
		for (int i=0;i<rowSize;i++)
		{
			for(int j=0;j<array[i].length;j++)
			{
				if(array[i][j]<min)
				{
					min= array[i][j];
				}
			}
		}
 System.out.println("minimum number is "+min);
	}

}
