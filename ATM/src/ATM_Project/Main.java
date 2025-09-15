package ATM_Project;

import java.io.IOException;
import java.util.Scanner;

public class Main {
public static void main(String[] args) throws IOException {
Scanner input = new Scanner(System.in);
int log_reg =0 ;
	Registration reg = new Registration();
Login lg = new Login();
System.out.println("Press 1 for the Registration\n Press 2 for the Login");
log_reg = input.nextInt();
input.nextLine();
switch (log_reg) {
case 1: {
	reg.register();
	String y_n ;
	
	System.out.println("Do you want to login: Y for yes and N for no: ");
	y_n = input.nextLine();
	if(y_n.equalsIgnoreCase("Y")) {
		lg.login();
	}else if (y_n.equalsIgnoreCase("N")) {
		break;
	} else {
		System.out.println("wrong input");
		
	}
	break;
}
case 2: {
	lg.login();
	break;
}
default:
	throw new IllegalArgumentException("Unexpected value: " + log_reg);
}

	

}}
