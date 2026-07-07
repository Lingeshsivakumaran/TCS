
import java.util.Scanner;

public class nearprime {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=n-1;
        int b=n+1;
        
        while(true){
            if(isPrime(a)){
                System.out.println(a);
                break;
            }
            if(isPrime(b)){
                System.out.println(b);
                break;
            }
            a--;
            b++;
        }
    }
    public static boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0) return false;
        }
        return true;
    }
}
