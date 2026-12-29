import java.util.Scanner;
public class atm{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        double balance = 1000;


        while (true){
            System.out.println("=========================");
            System.out.println("ATM SIMULATOR");
            System.out.println("========================= ");
              
System.out.println("MAIN MENU");
System.out.println("Enter the PIN:");
int x = sc.nextInt();
if (x==2007){
    System.out.println("Correct PIN");
    
}

else {
System.out.println("Incorrect PIN:");


continue;
}
   

System.out.println("MAIN MENU");


System.out.println("Please select an option:");
         System.out.println ("Enter 1 for Deposit");
         System.out.println("Enter 2 for Withdraw");
         System.out.println("Enter 3 for Check balance");
         System.out.println("Enter 4 for Exit");

         int choice = sc.nextInt();
           
         switch (choice) {
            case 1:
                System.out.println("Enter the amount to Deposit:");
                double depositamount = sc.nextDouble();
                if(depositamount<=0){
                System.out.println(" Invalid please Enter the value Greater than 0:");
                
                continue; 
            }
                else{
                    balance= depositamount+balance;
                    System.out.println("Your new balance is "+ balance);

                }

                break;

                case 2:
                System.out.println("Enter the amount to be withdraw:");
                double withdrawamount = sc.nextDouble();
                if(withdrawamount<=500){
                System.out.println("Amount must be greater than 500");
                
                continue; 
            }
            else if(withdrawamount>balance){
                System.out.println("insuffient balance");
                 
                continue;

            }
                else{
                    balance= balance - withdrawamount;
                    System.out.println("Your amount is withdraw");
                    System.out.println("Your new balance is "+ balance);

                }

                
                break;
                case 3:
                    System.out.println("Your balance is "+ balance);
                  
                   break;

                    case 4:
                        System.out.println("THANKYOU FOR VISIT");
                        return;
         
            default:
                System.out.println("Invalid option is selected please select between 1 ot 4 ");
                break;
         }




        }

    }
}

