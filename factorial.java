import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,i;
        System.out.println("Enter a value:");
        n = sc.nextInt();
        int fact=1;
        if (n==0){
            System.out.println("Factorial is:"+ 0);
        }
        for(i=1;i<=n;i++){
            fact = fact * i;
        }
        System.out.println("Factorial is:"+ fact);
        sc.close();
    }
}
