package ATM_Project;

import java.io.IOException;
import java.util.Scanner;

public class Menu  {
	int keynum;
	String filename;
public void menu(String filename) throws IOException {
	this.filename = filename;
	System.out.println(this.filename);
	
	Checkbalance chk = new Checkbalance();
	Deposit dp = new Deposit();
	Withdrawl wd = new Withdrawl();
	Transfer ts = new Transfer();
	Transaction_History trans = new Transaction_History();
	
	Scanner  input = new Scanner(System.in);
	while(keynum != 6) {
		System.out.println("==================================");
	     System.out.println("         💳 BANKING MENU 💳       ");
	     System.out.println("==================================");
	     System.out.println("1. Transaction History");
	     System.out.println("2. Withdraw");
	     System.out.println("3. Deposit");
	     System.out.println("4. Transfer");
	     System.out.println("5. Balance Check");
	     System.out.println("6. Quit");
	     System.out.println("==================================");
	     System.out.print("👉 Enter your choice: ");
	    
	     keynum = input.nextInt();
	     
	     switch (keynum) {
	     case 1:{
	    	 trans.transaction_history(this.filename);
	    	 break;
	     }
	     case 2: {
	    	 wd.withdrwal(this.filename);
	    	 break;
	     }
	     case 3:{
	    	 dp.deposit(this.filename);
	    	 break;
	     }
	     case 4 : {
	    	 ts.transfer(this.filename);
	    	 break;
	     }
		case 5: {
			
			chk.checkbalance(filename);
			break;
		}
		case 6: {
			  System.out.println("✅ Thank you for using our Banking System. Goodbye!");
	            break; // loop condition khatam ho jayegi (keynum == 6 → loop end)
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + keynum);
		}
	}
	 System.out.println("==================================");
     System.out.println("         💳 BANKING MENU 💳       ");
     System.out.println("==================================");
     System.out.println("1. Transaction History");
     System.out.println("2. Withdraw");
     System.out.println("3. Deposit");
     System.out.println("4. Transfer");
     System.out.println("5. Balance Check");
     System.out.println("6. Quit");
     System.out.println("==================================");
     System.out.print("👉 Enter your choice: ");
    
     keynum = input.nextInt();
     
     switch (keynum) {
     case 1:{
    	 trans.transaction_history(this.filename);
    	 break;
     }
     case 2: {
    	 wd.withdrwal(this.filename);
    	 break;
     }
     case 3:{
    	 dp.deposit(this.filename);
    	 break;
     }
     case 4 : {
    	 ts.transfer(this.filename);
    	 break;
     }
	case 5: {
		
		chk.checkbalance(filename);
		break;
	}
	case 6: {
		System.exit(0);
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + keynum);
	}
  
}

}
