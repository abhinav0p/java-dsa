import java.util.*;
public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);




        // print start pattern using Nested loop..!
// for(int i=1; i<=5; i++){     // this i is for -> no. of line we want.
//     for(int j=1; j<=i; j++){    // j is for -> how much start in each line.
//         System.out.print("*");   // here no use of println bcoz , we want starts in same line..
//     }
//     System.out.println();   // this will change the line after one iteration..
// }





// inverted start pattern.
// int n =10;     // how much start should be in first line
// for(int i=1; i<=n; i++){         //line starts from i=1; till line n.     
//     for(int j=1; j<=(n-i+1); j++){  // here j<=(n-i+i) means, for printing how much no. of start in first line = 5-1+1 = 5 (5 stars in first line)
//                                        //                                                  now for sceond line = 5-2+1 = 4 (4 stars in second line) 
//                                        //                                                  now for third line =  5-3+1 = 3 (3 stars in third line) so on..
//         System.out.print("*");
//     }
//     System.out.println();
// }


// print Half-Pyramid pattern

int n=5;
for(int i=1; i<=n; i++){
    for(int j=1; j<=i; j++){
        System.out.print(j);
    }
    System.out.println();
}


// characher pattern..!

// int n = 4;
// char ch = 'A';

// for(int i=1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//         System.out.print(ch);
//         ch++;
//     }
//     System.out.println();
// }












    }
}
