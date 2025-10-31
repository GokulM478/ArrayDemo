package array;

public class MaxNumberarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[][]= {{8,2},
				{34,43,12,6},
				{34,22,89},
				{88,33,76,43, 78, 90, 65}};
		int rowSize = array.length;
		int max = array[0][0];
		for (int i=0;i<rowSize;i++) // T 4RS4
		{
			for(int j=0;j<array[i].length;j++) // T 0<CS7  T
			{
				if(array[i][j]>max) //88>89 F
				{
					max=array[i][j]; //max=90
				}
			}
			
		}
		System.out.println("maximum number is "+max);	
	}

}
