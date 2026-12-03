/*A class: public class BankAccount{
    // attributes
    // Methods
}

An object: BankAccount account1 = new BankAccount();
*/

public class BankAccount{
      double balance = 1000;
      String accountNumber;
      String ownerName;

    

      void deposit(double amount){
          balance += amount;
          System.out.println("Depositing: " + balance);
      }

       void withdraw(double amount){
        if (amount >= balance){

            System.out.println("Insufficient Funds");
        }

        else{

          balance -= amount;
          System.out.println("Withdrawing: " + balance);
            
        }
          
      }

       void Details(String accountNumber, String ownerName){
         this.accountNumber = accountNumber;
         this.ownerName = ownerName;
          System.out.println("Account Number: " + accountNumber);
          System.out.println("Owner Name: " + ownerName);
      }
}


