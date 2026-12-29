import java.util.Scanner;
public class reverseanumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int n=sc.nextInt();
        int result=0;
       while (n !=0){
            int value =n%10;
             n = n/10;
            result = result*10+value;
        }
        
            System.out.println(result);
         
        

        

    }
    
}
