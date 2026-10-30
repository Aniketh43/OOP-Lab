import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args){
        int a;
        Scanner s= new Scanner(System.in);
        int n1=0;
        int n2=1;
        int temp;
        System.out.print("netr limit: ");
        a=s.nextInt();
        System.out.print(n1);
        for (int i=0;i<a-1;i++){
            
            System.out.print(n2);
            temp=n1;
            n1=n2;
            n2=n2+temp;
        }
        s.close();
    }
}
