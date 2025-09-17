class BankAccount {
    
    
    // Instance
    private String accountNumber;
    private String accountHolderName;
    private double balance;


    // Constructor
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        
        
        // ตรวจว่าเลขที่บัญชีเป็น 10 หลักไหม
        if (accountNumber == null || accountNumber.length() != 10 || !accountNumber.matches("\\d+")) {
            throw new IllegalArgumentException("Account number must be exactly 10 characters long");
        }

        // ยอดเงินในการเปิดบัญชีต้องไม่ต่ำกว่า 500
        if (initialBalance < 500) {
            throw new IllegalArgumentException("Initial balance must be at least 500");
        }

        
        
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }



    // ฝากเงิน (Deposit)
    public void deposit(double amount) {
        
        // เงินที่ฝากต้องมากกว่า 0
        if (amount <= 0) {
            
            System.out.println("Invalid deposit amount");
            
        } else {
            
            balance += amount;
            
            System.out.println("Deposited: " + amount);
        }
        
    }



    // ถอนเงิน (Withdraw)
    public void withdraw(double amount) {
        
        // ต้องถอนมากกว่า 0 และไม่มากกว่ายอดเงินคงเหลือ
        if (amount <= 0 || amount > balance) {
            System.out.println("Insufficient funds or invalid withdraw amount");
            
            
        } else {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        }
    }
    
    

    // ยอดเงินคงเหลือ (Check balance)
    public void checkBalance() {
        
        System.out.println("Current balance: " + balance);
    }



// Setter
public void setAccountHolderName(String accountHolderName) {
    this.accountHolderName = accountHolderName;
    }



// Getter
public String getAccountNumber() {
    return accountNumber;
    }


public String getAccountHolderName() {
    return accountHolderName;
    }


public double getBalance() {
    return balance;
    }



// ทำ StringFormat 1.6
@Override
public String toString() {
    
    return "############################################\n"
         + String.format("# Account Number : %-26s#\n", accountNumber)
         + String.format("# Account Holder : %-26s#\n", accountHolderName)
         + String.format("# Balance        : %-26.2f#\n", balance)
         + "############################################";
    
    
    }

    
}

        

// Testing
public class BankAccountTest {

    public static void main(String[] args) {
        
        
        try {
           BankAccount account = new BankAccount("0411200000", "Karina Bluu", 1000.0);
           account.checkBalance();
           account.deposit(500.0);
           account.checkBalance();
           account.withdraw(200.0);
           account.checkBalance();
           account.withdraw(2000.0);  // Should print an error message
           account.checkBalance();


           // Setter & Getter
           account.setAccountHolderName("Yu Jimin");
           
           System.out.println("Account Holder Name: " + account.getAccountHolderName());
            
            
            } catch (IllegalArgumentException e) {
            
            System.out.println(e.getMessage());
       }



       try {
           BankAccount invalidAccount = new BankAccount("12345", "Invalid Account", 400.0);
       
           
            } catch (IllegalArgumentException e) {
            
            System.out.println(e.getMessage());
       }
       
       
       
    // ชุดทดสอบเพิ่ม No.1
    try {
    
        // สร้างบัญชีชื่อเล่น
        BankAccount manow = new BankAccount("6752300895", "Noppawan Aungkatreerat", 800.0);

        manow.checkBalance();
        manow.deposit(-666.0);  // ฝากเงินติดลบ
        manow.withdraw(8888.0);  // ถอนเกินวงเงิน
        manow.withdraw(-44.0);   // ถอนติดลบ

        // ตรวจสอบยอดคงเหลือหลังทดสอบผิดปกติ
        manow.checkBalance();
        
        } catch (IllegalArgumentException e) {
        
        System.out.println(e.getMessage());
    }



    // ชุดทดสอบเพิ่ม No.2
    try {
        
        // สร้างการฝากเงินที่เงินไม่ถึงยอดที่สามารถเปิดบัญชีได้
        BankAccount failed = new BankAccount("6752300895", "์Noppawan Aungkatreerat", 200.0);
        
        } catch (IllegalArgumentException e) {
        
        System.out.println(e.getMessage());  // แสดงว่าเปิดบัญชีไม่สำเร็จ
    }
    
    
    
    // ชุดทดสอบเพิ่ม toString 1.6
    BankAccount account = new BankAccount("1234567890", "Chanakarn Kingkaew", 9999.50);
    
    System.out.println(account); 



   }

   
}