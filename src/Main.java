import java.util.*;

public class Main {

	public static void main(String[] args) {
		
		boolean active = true;
		
		ExpensesManager manager = new ExpensesManager();
		manager.checkFile();
		
		while (active) {
			
			
			System.out.println("Select action/number\n1. View total expenses\n2. View total expenses by category\n3. Add expense\n4. Remove expense\n5. Exit");
			Scanner askAction = new Scanner(System.in);
			int action = askAction.nextInt();
			
			ActionSelector selector = new ActionSelector(action);
			selector.invoke();
			
		}
		
		

	}

}
