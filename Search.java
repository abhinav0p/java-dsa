public class Search {


    public static int LinearSearch(int number[], int target){  // Linear Search..
        for(int i=0; i<=number.length-1; i++){
            if(target == number[i]){
                return i;
            }
        }
        return -1;
    }

    public static int getLargest(int number[]){  // Largest & smallest in Array..
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i<number.length; i++){
            if(largest < number[i]){
                largest = number[i];
            }
            if(smallest > number[i]){
                smallest = number[i];
            }
        }
        return largest;  
        // retrun smallest;
    }


    public static int BinarySearch(int number[],int target){   // Binary Search..

        int low = 0; int high = number.length-1;

        while(low<=high){
            int mid = (low + high) / 2;

            if(target == number[mid]){
                return mid;
            }
            if (target < number[mid]){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }

        return -1;
    }


 // Reverse An Array..!
public static void reverseArray(int number[]){
    int start = 0;
    int end = number.length-1;

    while(start<end){
        int temp = number[end];
        number[end] = number[start];
        number[start] = temp;

        start++;
        end--;
    }
    
}

public static void printPairs(int number[]){
    int totalpairs = 0;
    for(int i=0; i<number.length; i++){
        int current = number[i];
        for(int j=i+1; j<number.length; j++){
            System.out.print("(" + current + "," + number[j] + ") " );
            totalpairs++;
        }
        System.out.println();
    }
    System.out.println("Total no. of Pairs is: " + totalpairs);
    
}

public static void printSubArrays(int number[]){
    int maxsum = Integer.MIN_VALUE;
    int minsum = Integer.MAX_VALUE;
    int ts = 0;
   for(int i=0; i<number.length; i++){
    int start = i;
    for(int j=i; j<number.length; j++){
        int end = j;
        int sum = 0;
        for(int k=start; k<=end; k++){  // print..!
            System.out.print(number[k] +" "); //print subarrays..!
            sum += number[k];
         }
         System.out.println(" -> Sum = " + sum);
         if(sum>maxsum){
            maxsum = sum;
         }
         if(sum < minsum){
            minsum = sum;
         }
        ts++;
        System.out.println();
    }
     System.out.println();
   }
   System.out.println("Total no. of Sub Arrays is : " + ts);
   System.out.println("Maximum subarray sum is:  " + maxsum);
   System.out.println("Minumum subArray sum is: " + minsum);
  
}


public static void prefixSum(int number[]){   // in prefix we stores sum till i th index.
    int currSum = 0;
    int maxSum = Integer.MIN_VALUE;
    int prefix[] = new int [number.length];

    prefix[0] = number[0];    // sum of till 1st index is itself .

    for(int i=1; i<prefix.length; i++){
        prefix[i] = prefix[i-1] + number[i];
    }

    for(int i=0; i<number.length; i++){
        int start = i;
        for(int j=i; j<number.length; j++){
            int end = j;

            currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];

            if(currSum>maxSum){
                maxSum = currSum;
            }
        }
    }
    System.out.println("Maximum subArrray sum is: " + maxSum);
}

public static void kadanes(int number[]){

    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;

    for(int i=0; i<number.length; i++){
        currSum = currSum + number[i];
        if(currSum < 0){  // if currSumm is negative so store 0 in currSum.
            currSum = 0;
        }
        maxSum = Math.max(currSum, maxSum);
    }
    System.out.println("Maximum subarray  sum is: " + maxSum);
}



    public static void main(String args[]){
        int number[] = {2, 4, 6, 8, 10}; //
        int target = 6;


        // int index = LinearSearch(number, target);

        // if(index == -1){
        //     System.out.println("Not Found");
        // }
        // else{
        //     System.out.println("The Target Element is at: " + index);
        // }

        // System.out.println("The largest no. is " + getLargest(number));  // get largest no.
        // System.out.println("The target element is at " + BinarySearch(number, target)+ " index");

        // reverseArray(number);  // reversed array is made.
        // for(int i=0; i<number.length; i++){  // for printing new reversed array, this loop is..!
        //     System.out.print(number[i] + " ");  // printing from i=0 to i=array.length..!
        // }
        // System.out.println("");


        // printPairs(number);
        // printSubArrays(number);
        // prefixSum(number);
        kadanes(number);

    }
}
