import java.util.*;
public class areaofcircle {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Radius of Circle: ");
        float rad = sc.nextFloat();
        float area = 3.14f * rad *rad;
        System.out.println("The area of circle is: "+ area);
        sc.close();
     }
}
