package ATM_Project;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Transaction_History {
void transaction_history(String filename) throws IOException {
	File file = new File("C:\\Users\\Dell\\eclipse-workspace\\ATM\\src\\ATM_Project\\" + filename + ".txt");
	Scanner output = new Scanner(file);

	// Agar aap pehle 4 lines skip kar rahe the:
	for (int i = 0; i < 4 && output.hasNextLine(); i++) {
	    output.nextLine();
	}

	// 5th line (balance) read kar lo
	String location = "";
	if (output.hasNextLine()) {
	    location = output.nextLine();
	    System.out.println(location); // The Balance is:10900
	}

	// Ab baaki sab lines (transactions) read karo:
	List<String> lines = new ArrayList<>();
	while (output.hasNextLine()) {
	    String line = output.nextLine();
	    lines.add(line);
	    System.out.println(line); // har transaction line print hogi
	}

	output.close();


}
}
