package array;

public class OneDminimumnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[]={100,3,55,12,22,73};
		int min = array[0]; 
		for (int i = 0; i<array.length;i++)
		{
			if(min>array[i]) // min greater than arr[i]
			{
				min=array[i]; 
			}
		}System.out.println("minimum number is "+min);
	}

}
