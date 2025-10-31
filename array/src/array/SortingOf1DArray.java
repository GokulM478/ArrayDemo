package array;

public class SortingOf1DArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int a[] = {6, 7, 8, 7, 9};
		
		for (int i=0; i<=a.length-1; i++)
		{
			for (int j=i+1; j<a.length; j++)
			{
				if (a[i]==a[j]) 
				{
					System.out.println(a[i]);
				}
					
			  }	
			}
//		
//		        int a[] = {6, 7, 8, 7, 7, 7};
//		        for (int i = 0; i < a.length - 1; i++) {
//		            boolean isDuplicate = false;
//		            for (int j = 0; j < i; j++) {
//		                if (a[i] == a[j]) {
//		                    isDuplicate = true;
//		                    break;
//		                }
//		            }
//		            if (isDuplicate) {
//		                continue;
//		            }
//		            for (int j = i + 1; j < a.length; j++) {
//		                if (a[i] == a[j]) {
//		                    System.out.println(a[i]);
//		                    break;
//		                }
//		            }
//		        }
//		    }
//		}
	}

}
