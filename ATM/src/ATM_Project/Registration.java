package ATM_Project;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Registration {
	String username;
	String password;
	String Name;
	public void register() throws IOException {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter your Fullname");
		Name = input.nextLine();

		File file = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\" +Name+".txt");
		if(file.exists() == true) {
			System.out.println("Name Already Exist");
		}else {
			file.createNewFile();
			
			FileReader fr = new FileReader(file);
			FileWriter fw = new FileWriter(file);
			try(BufferedWriter bw = new BufferedWriter(fw)) {	
				
				
				
			bw.write("The Name of User is: "+Name);
			bw.newLine();
			System.out.println("\nEnter your Username: ");
			username = input.nextLine();
			bw.write("The username of this user is: "+username);
			bw.newLine();
			System.out.println("\nEnter your password");
			password = input.nextLine();
			bw.write("The password of this user is: "+password);
			bw.newLine();
			if(fr.read() == -1) {
				System.out.println("Successfull Created Account");	
			
			}
//			input.close();
		
		
		
	
		
		
		}
		
		catch(IOException e){
			System.out.println(e);
		}
		
		}
	
	
}
}
