import java.util.*;
public class RecursiveFactorial { //
    public static int factorial(int n){
        //stack frame is created for each recursive call
        if(n==0 || n==1){
            return 1;
        } else{
            return n*factorial(n-1);
        }
    }
    public static void main(String[] args) {
        // --- Stack Frame for main() created ---
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value : ");
        int num= sc.nextInt();
        System.out.println(RecursiveFactorial.factorial(num));

    }
}
