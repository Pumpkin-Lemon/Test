class Account {


/// instance variable
private double balance;
     
     public Account (double initialBalance) {
         
         if (initialBalance > 0.0) {
             
             balance = initialBalance;
     
        }
         
         
    }
     
     
     /// การฝากเงินเข้าบัญชี
     public void deposit (double amount) { 
         
         if (amount > 0) {
             
         balance = balance + amount;
             
         }
         
         
     }
     
     
     /// การถอนเงินออกบัญชี
     public void withdraw (double amount) { 
         
         
         if (balance >= amount) {
             
         balance = balance - amount;
         
        } else {
            
            System.out.println("ยอดเงินของท่านไม่เพียงพอในวงเงิน");
        }
    }
     
     
     /// ดูยอดเงินในบัญชี
     public double getBalance() { 
         
         return balance;
     
         
        }

    
    }


public class AccountTest {

public static void main (String [] args) {


        // เงิน 100
        Account me = new Account(100); 
        
        
        // เงิน 100 + 300 = 400
        me.deposit(300); 
        System.out.println(me.getBalance()); 
        
        
        // เกินวงเงิน
        me.withdraw(500); 
        System.out.println(me.getBalance());    
    
    
    }
    
        
}