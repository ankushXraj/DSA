
// Example 1
// Input: nums = [2, 5, 1, 9, 3]

// Output: 9

// Explanation: Among all elements, 9 is the greatest value

public class LargestElement {
public static void main(String[] args) {
    int arr []= {6,3,77,4,4,8,7,6}; // random input liya hai 
    int largest = arr [0]; 

    for(int i = 1 ;   i < arr.length ; i++){

    if (arr[i]> largest) {
    largest = arr [i];
    } 

}
    System.out.println("largest element = " + largest);

}
    
}  

// expected output 77 