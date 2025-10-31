package array;

public class Addlengtharray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int array[] = {1, 2, 3};
		
		int length = array.length; //array.length gives the size of the array (here, 3).
 
		for (int aa:array) //This is an enhanced for loop (for-each loop).
		{
			System.out.println(aa); //O/p: 1 2 3 
		}
		
		int element = 4; //You want to add a new element (4) to the array.
		
		int newArray[] = new int[length+1]; //Creates a new array of size 4 (old length 3 + 1).
		
		for (int i=0; i<=length-1; i++)
		{
			newArray[i] = array[i]; //Copies each element from array into newArray.
		}                            //newArray = {1, 2, 3, 0}
		
		newArray[length] = element ; //Assigns 4 to the last position of newArray.
		
		for (int aa:newArray)
		{
			System.out.println(aa); //Prints the new array.
		}
 	}

}
