 import java.util.Scanner;
public class neon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.println("Enter a number");
    int num = sc.nextInt();
    int result=0;
    int square = num *num;
    int n;
    while (square != 0){
        n = square%10;
         result = result+n;
         square = square/10;
 
    }
    if(result ==num){
System.out.println(result +" "+"Number is neon");
    }
    else{
        System.out.println("The number is not neon");
    }
    
    }
}
