// Steps for binary serch are below please check it!
import java.util.Scanner;  //i used this because we have to ask from user

class BinarySearch {

    // Member-1 Kamal Deep Raj ; Reg. 24157142007

    // Member-2 Ashish Kr. ; Reg. 24157142006

    public static int binarySearch(int[] arr, int key) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // if the element is not found in the array, return -1
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];  // here n is the size of array
        System.out.println("Enter sorted elements:"); // here aking user to enter the sorted elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();   
        }
        System.out.print("Enter element to search: "); //here asking user to enter the element to search
        int key = sc.nextInt();
        int result = binarySearch(arr, key); // arr and key are passed to the binarySearch method for searching the element in the array
        if (result != -1) {
            System.out.println("Element found at index: " + result); // + is used to concatenate the string with the result
        } else {
            System.out.println("Element not found"); // if the result is -1 then the element is not found in the array
        }

        sc.close(); // you can say to free the memory used by the scanner object
    }
}

//----------A-------L--------G------------O------------R--------------I---------------T-----------------H--------------------------M----

/* Here is the Simple Aglorithm for Binary search 
Binary Search is a method to find an element in a sorted array by repeatedly dividing the search space in half.
Below are the septs that required for binary search 
Step 1:Read the number of elements n.
Step 2:Input the sorted array.
Step 3:Read the element to be searched (key).
Step 4:Set low = 0 and high = n - 1.
Step 5:Repeat while low <= high:
Step 6:Find mid = (low + high) / 2.
Step 7:If array[mid] == key, display "Element found" and stop.
Step 8:If array[mid] < key, set low = mid + 1.
Step 9:Otherwise, set high = mid - 1.
Step 10:If the loop ends, display "Element not found".
Step 11:Stop.
 */