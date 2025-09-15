package ATM_Project;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Checkbalance {
	
	String filename;
//	String balance;
	int pervious_deposit_value;
public void checkbalance(String filename) throws IOException {
	File file = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\" +filename+".txt");
	FileReader fr = new FileReader(file);
try(BufferedReader br = new BufferedReader(fr)){
	Scanner output = new Scanner(file);
	output.nextLine();
	output.nextLine();
	output.nextLine();
	String location;
	try {
		location= output.nextLine();
		String updatelocation =location.substring(15);
		pervious_deposit_value = Integer.valueOf(updatelocation.trim());
			System.out.println("Total Balance in your Account is : " +pervious_deposit_value);
	}catch(Exception e) {
		System.out.println("Pervious balance is zero because of new acoount ");
	}

	}catch(IOException e) {
		System.out.println(e);
	}
//	 System.out.println(filename);
}
	
	
}

