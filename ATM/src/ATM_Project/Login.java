package ATM_Project;

import java.io.BufferedReader;
import java.io.File;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Login extends Registration{
	Menu menu = new Menu();
	String compareUsername;
	String comparePassword;
	public String filename;
	public void login() throws IOException {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter your name: ");
		filename = input.nextLine();
		
	File file = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\"+filename+".txt");
	FileReader fr = new FileReader(file);
	try(BufferedReader br = new BufferedReader(fr)){
		
		Scanner output = new Scanner(file);
		System.out.println("Enter the username of you account: ");
		username = input.nextLine();
		output.nextLine();
		String output_username = output.nextLine();
		if(username.equals(output_username.substring(30)) ) {
			System.out.println(output_username);
			compareUsername = output_username.substring(30);
		}
	
		
		System.out.println("\nEnter the password of your account");
		password = input.nextLine();
		
		String output_password = output.nextLine();
		if(password.equals(output_password.substring(30)) ) {
			System.out.println(output_password);
			comparePassword = output_password.substring(30);
		}	
	if(compareUsername.equals(username) && comparePassword.equals(password)) {
		System.out.println("Successfully Login");
		
		menu.menu(filename);
	}else if(!compareUsername.equals(username) || !comparePassword.equals(password)) {
		System.out.println("Wrong username or password");
	}
	
		output.close();
	}catch(IOException e) {
//		System.out.println(e);
		System.out.println("File not found");
	}
	
}
//	public Login(String filename) {
//		filename = this.filename;
//	}
}
