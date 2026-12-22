public class Typecasting {
    public static void main(String args[]){
        float a = 25.19f;  // here we forcefully converted float into int , but with lossy conversion .
        int b = (int) a;   // its removed the decimal part.
        System.out.println(b); 
        System.out.println(a);  
    }
}
