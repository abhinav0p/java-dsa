public class function {


// print hello world 3 times using function.
public static void printhelloworld(){         // we made a function printhelloworld() to print hello world 3 times.
    System.out.println("Hello World.!");
    System.out.println("Hello World.!");
    System.out.println("Hello World.!");
   
}




// claculate sum of two numbers using function.
public static int calculateSum(int num1, int num2){
    int sum = num1 + num2;
    return sum;
}



// calculate product of two numbers using function.
public static int multiply(int num1, int num2){
    int product = num1*num2;
    return product;
}




// find factorial of a number using function..!
public static int factorial(int num){
    int fact = 1;
    for(int i=1; i<=num; i++){
        fact = fact * i;
        
    }
    return fact;           // write this line in main function to run it , - int fact = factorial(4);
                                                     //                      System.out.println(fact);  or System.out.println(factorial(4));

}





// calculate binomial coefficient using function..!
public static int bincoeff(int n, int r){
    int fact_n = factorial(n);
    int fact_r = factorial(r);
    int fact_rn = factorial(n-r);

    int binomial = fact_n/(fact_r * fact_rn);
    return binomial;

}





// function overloading..!!         

// function overloading using parameters..!
public static int sum(int a, int b){
    return a+b;
}
public static int sum(int a, int b, int c){
    return a+b+c;
}
  
// function overloading using datatype..!
public static float sum(float a, float b){
    return a+b;
}





// check if Number is prime or not..!
// public static boolean isPrime(int n){
// if(n<=2){
//     return true;
// }

//     for(int i=2; i<=n-1; i++){
//         if(n%i==0){      // if n got completely divided by any other no. except 1 and n , so it will be non-prime no.
//             return false;
//         }
//     }                  // and hence that no. is non-prime so it will be prime , so thats why True.
//     return true;
// }

// Optimized version of checking Prime no.
public static boolean isPrime(int n){
    if(n==2){
        return true;
    }
    for(int i=2; i<=Math.sqrt(n); i++){
        if(n%i==0){
            return false;
        }
    }
    return true;
}


// Prime in Range..!
public static void primeinRange(int n){
    for(int i=2; i<=n; i++){
        if(isPrime(i)){
            System.out.print(i + " ");
        }
    }
    System.out.println();
}


// Binary to Decimal.
public static void binToDec(int binNum){
    int myNum = binNum; // we stored input i.e.,binNum to myNum boz , for better good looking output..
    int pow = 0; // initiated the pow with 0.
    int decNum = 0; // for storing the answers/output till loops runs.
    

    while(binNum>0){
        int lastDigit = binNum % 10;  // here (binNum % 10) will give the last Digit of the binNum.
        decNum = decNum + (lastDigit * (int)Math.pow(2, pow));  // converting logic.
        binNum = binNum / 10;  // here (binNum / 10) will remove the last Digit of binNum.
        pow++;  // pow will incremented after every iteration.
    }
    System.out.println("decimal of " + myNum + " is " + decNum);

}

// Decimal to Binary.
public static void decToBin(int decNum){
    int myNum = decNum;
    int pow = 0;
    int binNum = 0;

    while(decNum > 0){
        int rem = decNum % 2; // its find of out the reminder if any given no. is divided by 2. 
        binNum = binNum + (rem * (int)Math.pow(10, pow));
        pow++;
        decNum = decNum / 2;  // its give the quotient.
    }
    System.out.println("binary of "+ myNum + " is " + binNum);
}




                    // Question Practices.

// 1. Write a Java method to compute the average of three numbers

public static double average(double num1, double num2, double num3){
    double avg = (num1+num2+num3)/3;
    return avg;
}

// Write a method named isEven that accepts an int argument. 
// The method should return true if the argument is even, or false otherwise. Also write a program to test your method.

// public static boolean isEven(int number){
//     if(number % 2 == 0){
//         return true;
//     }
//     else{
//         return false;
//     }

// }
// public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
//     int num;

//     System.out.print("Enter an Integer: ");
//     num = sc.nextInt();

//     if(isEven(num)){
//         System.out.println("the number " + num + " is " + " even.");
//     }
//     else{
//         System.out.println("the number " + num + " is " + "odd.");
//     }
// }
// }





// Write a Java program to check if a number is a palindrome.

public static void checkPalindrome(int num){
    int orgiNum = num;
    int newNum = 0;
    int lastdigit;

    while(num>0){
    lastdigit = num % 10;
    newNum = newNum * 10 + lastdigit;
    num = num / 10;
    }
    if(newNum == orgiNum){
        System.out.print("The number "+ orgiNum + " is a Palindrome.");
    }
    else{
        System.out.print("The number "+ orgiNum+ " is not a Palindrome.");
    }

    System.out.println();
}


// Write a Java method to compute the sum of the digits in an integer.
public static int sumOfDigits(int num){
    int sum =0;
    int lastDigit;

    while(num>0){
        lastDigit = num % 10; // for finding thr last digit.
        sum = sum + lastDigit;
        num = num / 10;  // for removing the last digit
    }
    return sum;
}


    public static void main(String args[]){
      System.out.println(sumOfDigits(224455));
       
        
}
}
