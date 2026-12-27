//   public static void main (String args[]){              // syantax -> datatype arrayName[] = new datatype [size];
//                                                           // once the Array is created we can not change the size of Array during execution.
// //     int marks[] = new int[7];
// //    String fruits[] = {"mango", "apple", "papaya"};
// //    marks[2] = 5;    // we inserted the element at specific index. Another option is by using loops.
// //    System.out.println(Arrays.toString(marks));          // dy default an Array stores 0/NULL in array if  no element is there..!
// //    System.out.println(Arrays.toString(fruits));
   


// Scanner sc = new Scanner(System.in);

// int marks[] = new int[50];   // here we created an Array and inserting element by user input. using scanner.

// System.out.println("Enter the marks of Physic: ");
// marks[0] = sc.nextInt(); // phy
// System.out.println("Enter the marks of Chemestry: ");
// marks[1] = sc.nextInt(); // chem
// System.out.println("Enter the marks of Maths: ");
// marks[2] = sc.nextInt(); // maths


// System.out.println("Physic: "+ marks[0]);
// System.out.println("Chemestry: "+ marks[1]);
// System.out.println("Maths: "+ marks[2]);


// int percentage = (marks[0] + marks[1] + marks[2])/ 3;
// System.err.println("Percentage: "+ percentage+ "%");

// System.out.println("Length os Array is: "+ marks.length);  //for checking the Length of an Array. 

// // suppose we have to update the marks so 
// // marks[2] = marks[2] + 2;     // here marks of index 2 is updated to +2 . 
// // System.out.println("Updated Maths marks: "+ marks[2]);


//   }  
// }

public class arrayCC{


  public static boolean containDuplicate(int num[]){  // Brute force approach
    for(int i=0; i<num.length; i++){
      for(int j=i+1; j<num.length; j++){
        if(num[i] == num[j]){
          return true;
        }
      }
      
    }
    return false;
    
  }


  public static void update(int marks[]){  // here we updated the Marks , which was in main function. boz array uses pass-by-reference.
    for(int i=0; i<marks.length; i++){
      marks[i] = marks[i] + 1;
    }
  }
  public static void main(String[] args) {
     // int marks[] = {96, 95, 92};
      // update(marks);

      // for(int i=0; i<marks.length; i++){
      //   System.out.print(marks[i] +" ");
      // }
      // System.out.println();


      int num[] = {1,1,2,3,4,7,5};
      System.out.println(containDuplicate(num));
  }
}
