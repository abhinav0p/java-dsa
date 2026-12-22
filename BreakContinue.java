import java.util.*;
public class BreakContinue {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);



// Break Statment , for exiting the after the condition fullfilled.


    // keep entring numbers until user enters a multiple of 10.

// do{
//     System.out.println("Enter a number: ");     // this is with do while loop.
//     int n = sc.nextInt();
//     if(n%10==0){
//         break;
//     }
//     System.out.println(n);
// } while(true);


// for(;;){        // this is with for loop, same question as above.
//     System.out.println("Enter a number: ");
//     int n = sc.nextInt();
//     if(n%10==0){
//         break;
//     }
//     System.out.println(n);
// }



// continue statment . to skip an iteration.
// int n = 5;
// for(int i=0; i<=n; i++){
//     if(i==3){           // here 3 is skipped.
//         continue;
//     }
//     System.out.println(i);
// }




// display all number entered by user except multiples of 10.

do{
    System.out.println("Enter a number: ");
    int n = sc.nextInt();
    if(n%10==0){
        continue;
    }
    System.out.println(n);
}while(true);






}
}
