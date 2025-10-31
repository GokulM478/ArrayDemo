package array;

public class MemoryWastage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[] = new int[1000];   // using new keyword
		array[1] = 20;
		array[10]=30;
		for (int aa:array )
		{
			System.out.println(aa);
		}
	}

}
