/*
* Name: Ch8PeerReview 
* Purpose: Write the following method that returns the location of the largest element in a two-
dimensional array.
* Programmer: Sham Nemer
* Date: 10 / 1 / 2025
*/ 
// Importing the Scanner class for user input
import java.util.Scanner; 

// Creating the LargestElement class
public class LargestElement {
    // Creating a method to locate the largest element in a 2D array
    public static int[] locateLargest(double[][] a){ 
        // Intializing an array and the variable that will keep track of the largest number
        int[] location = new int[2];
        double largest = a[0][0];
        // Iterating through the 2D array to find the largest number and its location
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[i].length; j++){
                // checking through each element to see if it is larger than the current largest
                if(a[i][j] > largest){
                    largest = a[i][j];
                    location[0] = i;
                    location[1] = j;
                }
            }
        }
        return location;
    }
    // Creating the main method 
        public static void main(String[] args) {
        // Creating a Scanner object to take user input and asking for user input of information on the 2d array
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter the number of rows and columns in the array: ");
        // Initializing the rows and columns of the 2D array
        int rows;
        rows = userInput.nextInt();
        int columns;
        columns = userInput.nextInt();
        double[][] array = new double[rows][columns];
        // Asking the user to input the elements of the 2D array
        System.out.println("Enter the array: ");
        // Iterating through the 2D array to fill it with user input
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                array[i][j] = userInput.nextDouble();  
            }
        }
        // Calling the locateLargest method and printing the location of the largest element
        int[] largestLocation = locateLargest(array);
        System.out.println("The location of the largest element is at (" + largestLocation[0] + ", " + largestLocation[1] + ")");
    
    }
}
