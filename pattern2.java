public class pattern2 {

// Hollow Rectangle Pattern..!    
public static void hollow_Rectangle(int rows, int colns){
    for(int i=1; i<=rows; i++){
        for(int j=1; j<=colns; j++){
            if(i==1 || i==rows || j==1 || j==colns){
                System.out.print("*");
            }
            else{
                System.out.print(" ");
            }
        }
        System.out.println();
    }
    
}

// Inverted and Rotated Half-Pyramid..!
public static void halfPyramid(int rows){
    for(int i=1; i<=rows; i++){
        for(int j=1; j<=rows-i; j++){
            System.out.print(" ");
        }
        for(int j=1; j<=i; j++){
            System.out.print("*");
        }
        System.out.println();
    }
}


// inverted half-pyramid with number..!
public static void halfNumPyramid(int rows){
    for(int i=1; i<=rows; i++){
        for(int j=1; j<=rows-i+1; j++){
            System.out.print(j);
            }
        System.out.println();
        
    }
    
}

public static void floyds_Triangle(int n){
    int count = 1;
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            System.out.print(count+ " ");
            count++;
        }
        System.out.println();
    }
}


public static void zero_one_triangle(int n){
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            if((i+j)%2 == 0){
                System.out.print(" 1 ");
            }
            else{
                System.out.print(" 0 ");
            }
        }
        System.out.println();
    }
}



public static void butterfly_pattern(int n){
    // 1st half
    for(int i=1; i<=n; i++){

        //stars -> i
        for(int j=1; j<=i; j++){
            System.out.print("*");
        }
        // spaces -> 2*(n-i)
        for(int j=1; j<= 2*(n-i); j++){
            System.out.print(" ");
        }
        //stars -> i
        for(int j=1; j<=i; j++){
            System.out.print("*");
        }
        System.out.println();
    }
    

    // 2nd half
    for(int i=n; i>=1; i--){

         //stars -> i
        for(int j=1; j<=i; j++){
            System.out.print("*");
        }
        // spaces -> 2*(n-i)
        for(int j=1; j<= 2*(n-i); j++){
            System.out.print(" ");
        }
        //stars -> i
        for(int j=1; j<=i; j++){
            System.out.print("*");
        }
        System.out.println();
    }
}


public static void solid_rhombus(int n){
    for(int i=1; i<=n; i++){

        // spaces
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }
        // stars
        for(int j=1; j<=n; j++){
            System.out.print("*");
        }
        System.out.println();
    }
    

    for(int i=n; i>=1; i--){
        // spaces
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }
        // stars
        for(int j=1; j<=n; j++){
            System.out.print("*");
        }
        System.out.println();

    }
    
}


public static void hollow_rhombus(int n){
    for(int i=1; i<=n; i++){

        //spaces
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }

        // stars -> hollow rectangle , so it will automatiacllyconverted into hollow rhombus

        for(int j=1; j<=n; j++){
            if(i == 1 || i == n || j == 1 || j == n){
                System.out.print("*");
            }
            else{ 
                System.out.print(" ");
        }
        }
        System.out.println();
    }
}


public static void diamond_pattern(int n){
    // 1st half
    for(int i=1; i<=n; i++){

        // spaces
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }

        // stars
        for(int j=1; j<=((2*i) - 1); j++){
            System.out.print("*");
        }
        System.out.println();
    }

    // 2nd half
    for(int i=n; i>=1; i--){
        // spaces
        for(int j=1; j<=(n-i); j++){
            System.out.print(" ");
        }

        // stars
        for(int j=1; j<=((2*i) - 1); j++){
            System.out.print("*");
        }
        System.out.println();
    }
}


public static void main(String args[]){
    // floyds_Triangle(5);
    // halfNumPyramid(5);
    // halfPyramid(5);
    // zero_one_triangle(5);
    // butterfly_pattern(5);
    // solid_rhombus(5);
    // hollow_rhombus(5);
    // diamond_pattern(6); 
   
    }
}