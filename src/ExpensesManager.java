import java.io.*;
import java.util.*;

public class ExpensesManager {

	File expenses = new File("src//Saves//expenses.txt");
	int totalExpense;
	boolean active = true;

	public void checkFile() {

		try {

			if (expenses.createNewFile()) {

				System.out.println("Save file created");

			}

			else {

				System.out.println("Save file loaded");

			}

		} catch (IOException e) {

			System.out.println("An error has occured");
			e.printStackTrace();

		}

	}

	public void viewTotal() {

		try {

			FileReader readExpense = new FileReader(expenses);
			BufferedReader read = new BufferedReader(readExpense);

			while (active) {

				String x = read.readLine();

				if (x == null) {

					active = false;
					read.close();
					System.out.println("Total expenses: $" + totalExpense);

				} else {

					// System.out.println(x);
					int y = convertTotalValue(x);
					// System.out.println(y);
					totalExpense += y;

				}

			}

		} catch (IOException e) {

			System.out.println("Error reading file");
			e.printStackTrace();

		}

	}

	public void viewCategorizedTotal(String category) {

		try {

			FileReader readExpense = new FileReader(expenses);
			BufferedReader read = new BufferedReader(readExpense);

			boolean active = true;

			while (active) {

				String x = read.readLine();

				if (x == null) {

					active = false;
					read.close();
					System.out.println("Total expenses: $" + totalExpense);
					break;

				}

				String[] breakdown = x.split("\\.");
				x = breakdown[2];
				String xName = breakdown[0];
				
				if (xName.equalsIgnoreCase(category)) {

					int y = convertTotalValue(x);
					totalExpense += y;

				}
				else {
					
					System.out.println("Category does not exist");
					
				}

			}

		} catch (IOException e) {

			System.out.println("Error reading file");
			e.printStackTrace();

		}

	}

	public void addExpense(String expenseName, int expenseValue, String expenseCategory) {

		try {

			FileWriter writeExpense = new FileWriter(expenses, true);
			BufferedWriter write = new BufferedWriter(writeExpense);
			write.write(expenseCategory + "." + expenseName + "." + expenseValue);
			write.newLine();
			write.close();
			System.out.println("Written to file.");

		} catch (IOException e) {

			System.out.println("Error, save file not found");
			e.printStackTrace();

		}

	}

	public void removeExpense(String expenseToDelete) {

		boolean removeActive = true;
		boolean found = false;
		
		ArrayList<String> arrayOfLines = new ArrayList<String>();

		try {

			int line = 0;

			FileReader readExpense = new FileReader(expenses);
			BufferedReader read = new BufferedReader(readExpense);

			while (removeActive) {

				String x = read.readLine();
				
				if (x == null && found == true) {

					removeActive = false;
					System.out.println("Expense removed");
					//System.out.println(arrayOfLines + "a");
					read.close();
					rewrite(arrayOfLines);
					break;

				} else if (x == null && found == false) {
					
					System.out.println("Expense does not exist");
					break;
					
				}
				

				String[] arr = x.split("\\.");
				String xName = arr[0];
				
				if (xName.equalsIgnoreCase(expenseToDelete)) {

					found = true;
					line++;
					//System.out.println("expense found on line " + line);
				}

				else {

					arrayOfLines.add(x);
					line++;
					//System.out.println(line);

				}

			}

		} catch (IOException e) {

			System.out.println("Error reading file");
			e.printStackTrace();

		}

	}

	public void rewrite(ArrayList<String> content) {

		try {

			// accessing it while not in append mode will rewrite the file
			FileWriter writeExpense = new FileWriter(expenses, false);
			BufferedWriter writeNew = new BufferedWriter(writeExpense);
			int index = content.size();

			String arrayAsString = content.toString();
			//System.out.println(arrayAsString + "b");
			arrayAsString = arrayAsString.replace("[", "");
			arrayAsString = arrayAsString.replace("]", "");

			String[] placementArray = arrayAsString.split(", ");
			//System.out.println(Arrays.toString(placementArray) + "c");

			for (int i = 0; i < index; i++) {

				writeNew.write(placementArray[i]);
				writeNew.newLine();

			}

			writeNew.close();

		} catch (IOException e) {

			System.out.println("Error occured during file writer config");
			e.printStackTrace();

		}

	}

	public void exit() {

	}

	public int convertTotalValue(String x) {

		// review understanding of this
		int value = Integer.parseInt(x.substring(x.lastIndexOf(".") + 1));

		return value;

	}

}