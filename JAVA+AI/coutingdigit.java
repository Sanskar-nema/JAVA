import java.util.Scanner;
public class coutingdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           System.out.println("Enter the number");
     int num = sc.nextInt();
     int count =0;
     ;
     while(num !=0){
        int n = num%10;
        num = num/10;
    count ++;

     }
     System.out.println("The total number of count in this number is : "+count);

                  
    }
}