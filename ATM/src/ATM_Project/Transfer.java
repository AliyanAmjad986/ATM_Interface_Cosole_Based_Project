package ATM_Project;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Transfer {
String name;
int moneyinput;
int pervious_deposit_value;
int ownpervious_deposit_value;
int new_balance;
int newown_balance;
String owndata;
String data;
String change_date_to_string;
	public void transfer(String filename) throws FileNotFoundException {
		File ownfile = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\" +filename+".txt");
		Scanner input = new Scanner(System.in);
	System.out.println("Enter the name of account where you want to send the money: ");
	name = input.nextLine();

	 Date current = new Date();
	
	File transferfile = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\" +name+".txt");
	Scanner ownput = new Scanner(ownfile);
	Scanner output = new Scanner(transferfile);
	System.out.println("How many money you want to transfer ");
	moneyinput = input.nextInt();
	
//		bw.write("The Balance is: ");
	try {
	 data = String.valueOf(moneyinput);// here
	owndata = String.valueOf(moneyinput);
	change_date_to_string = String.valueOf(current);
	
output.nextLine();
output.nextLine();
output.nextLine();
ownput.nextLine();
ownput.nextLine();
ownput.nextLine();
String location;
String ownlocation;

location= output.nextLine();
ownlocation = ownput.nextLine();
String updatelocation =location.substring(15);
String ownupdatelocation = ownlocation.substring(15);
pervious_deposit_value = Integer.valueOf(updatelocation.trim());
ownpervious_deposit_value = Integer.valueOf(ownupdatelocation.trim());
if(ownpervious_deposit_value < moneyinput || moneyinput < 0) {
	System.out.println("Insufficent Balance or Negative value not allowed");//file empty problem
}

	else {
		System.out.println("Your Own Previous Balance: " +ownpervious_deposit_value);
		try {	

			new_balance = pervious_deposit_value + moneyinput;

			newown_balance = ownpervious_deposit_value - moneyinput;
			 


			String convert_new_deposit_value_to_String = String.valueOf(new_balance);
			String ownconvert_new_deposit_value_to_String = String.valueOf(newown_balance);
			//System.out.println("Your New Balance is: "+ new_balance);
			System.out.println("Your Own new Balance is: "+ newown_balance);
			List<String> lines = new ArrayList<>();
			Scanner reader = new Scanner(transferfile);
			while (reader.hasNextLine()) {
			      lines.add(reader.nextLine());
			  }
			reader.close();

			//lines.set(3, "The Balance is:" + convert_new_deposit_value_to_String);
			if (lines.size() > 3) {
				    // Agar 4th line exist karti hai to usko update karo
				    lines.set(3, "The Balance is:" + convert_new_deposit_value_to_String);
				} else {
				    // Agar 4th line hi nahi hai to nayi line add karo
				    lines.add("The Balance is:" + data);
				}
			FileWriter fw = new FileWriter(transferfile);
			BufferedWriter bw = new BufferedWriter(fw);
			 for (String line : lines) {
			        bw.write(line);
			       
			        bw.newLine();
			    }
			 bw.write("Received: "+ moneyinput+" on "+change_date_to_string +" from " + name);
			 bw.close();
				
			//for own file
			 List<String> ownlines = new ArrayList<>(); 
			 Scanner ownreader = new Scanner(ownfile);
			 while (ownreader.hasNextLine()) {
			       ownlines.add(ownreader.nextLine());
			   }
			 ownreader.close();

			 //lines.set(3, "The Balance is:" + convert_new_deposit_value_to_String);
			 if (ownlines.size() > 3) {
			 	    // Agar 4th line exist karti hai to usko update karo
			 	    ownlines.set(3, "The Balance is:" + ownconvert_new_deposit_value_to_String);
			 	} else {
			 	    // Agar 4th line hi nahi hai to nayi line add karo
			 	    ownlines.add("The Balance is:" + owndata);
			 	}
			 FileWriter fw2 = new FileWriter(ownfile);
			 BufferedWriter bw2 = new BufferedWriter(fw2);
			  for (String ownline : ownlines) {
			         bw2.write(ownline);
	      
			         bw2.newLine();
			     }
			   bw2.write("Send: "+ moneyinput+" on "+change_date_to_string + " to "+ name);
			  bw2.close();
			  System.out.println("Successfully Transfer");
			 
			  
			 
			}catch (IOException e) {
				System.out.println(e);
			}
	}}
		catch(Exception e) {
			System.out.println("Pervious balance is zero because of new acoount ");
		}
	}}
	

	
