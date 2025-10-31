package array;

public class OneDmaximumnumb {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			int array[]={100,3,55,12,22,73}; //You created an array with values
			
			int max = array[0];                 //You assume the first element (100) is the maximum for now.
			
			for (int i = 0; i<array.length;i++) //Loop runs from i = 0 to i = array.length-1
			{
				if(max<array[i])                //Each time, it compares the current element array[i] with the current max
				{                               //If array[i] is greater than max, then max is updated.
					max=array[i]; 
				}
				                               //Step-by-step execution
                                               //Start: max = 100
                                               //i=0 → array[0]=100 → (100 < 100? No) → max stays 100
                                               //i=1 → array[1]=3 → (100 < 3? No) → max stays 100
                                               //i=2 → array[2]=55 → (100 < 55? No) → max stays 100
                                               //i=3 → array[3]=12 → (100 < 12? No) → max stays 100
                                               //i=4 → array[4]=22 → (100 < 22? No) → max stays 100
                                               //i=5 → array[5]=73 → (100 < 73? No) → max stays 100
			}System.out.println("maximum number is "+max);
		}
	}

	
	