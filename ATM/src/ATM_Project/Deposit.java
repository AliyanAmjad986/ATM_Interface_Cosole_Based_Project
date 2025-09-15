package ATM_Project;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Deposit {
	int balance;
	
	int depositinput;
	int new_deposit_value;
	int pervious_deposit_value;
	String change_date_to_string;
	
public void deposit(String filename) throws IOException {
	  
		File file = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\"+filename+".txt");

FileReader fr = new FileReader(file);
Date current = new Date();
BufferedReader br = new BufferedReader(fr);
		Scanner output = new Scanner(file);	
		
		
		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the amount you want to deposit: ");
		depositinput = input.nextInt();
		input.nextLine();
		if(depositinput < 0 ) {
			System.out.println("Negative Value not allowed");
		}else {
			try{
//				bw.write("The Balance is: ");
			
				
				String data = String.valueOf(depositinput);// here
				 change_date_to_string = String.valueOf(current);
			output.nextLine();
			output.nextLine();
			output.nextLine();
			String location;
			try {
				location= output.nextLine();
				String updatelocation =location.substring(15);
				pervious_deposit_value = Integer.valueOf(updatelocation.trim());
					System.out.println("Previous Balance: " +pervious_deposit_value);
			}catch(Exception e) {
				System.out.println("Pervious balance is zero because of new acoount ");
			}
			
			
		
				new_deposit_value = pervious_deposit_value + depositinput;
				String convert_new_deposit_value_to_String = String.valueOf(new_deposit_value);
				System.out.println("the total balance is: "+ new_deposit_value);
				List<String> lines = new ArrayList<>();
				  Scanner reader = new Scanner(file);
				 while (reader.hasNextLine()) {
		                lines.add(reader.nextLine());
		            }
				 reader.close();
				
//			     lines.set(3, "The Balance is:" + convert_new_deposit_value_to_String);
				 if (lines.size() > 3) {
					    // Agar 4th line exist karti hai to usko update karo
					    lines.set(3, "The Balance is:" + convert_new_deposit_value_to_String);
					} else {
					    // Agar 4th line hi nahi hai to nayi line add karo
					    lines.add("The Balance is:" + data);
					}
				FileWriter fw = new FileWriter(file);
				BufferedWriter bw = new BufferedWriter(fw);
				 for (String line : lines) {
		                bw.write(line);
		                bw.newLine();
		            }
				 bw.write("Deposit: "+ depositinput+" on "+change_date_to_string);
				 bw.close();
				
//				bw.write();
				
			}
			
		catch (IOException e) {
				System.out.println(e);
			}
		;
		  
			
		}
		}
		
	}
