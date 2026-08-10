import java.util.*;

public class ActionSelector {

	int action;
	
	ActionSelector(int action) {
		
		this.action = action;
		
	}
	
	public int getAction() {
		
		return action;
		
	}
	
	public void invoke() {
		
		ExpensesManager expense = new ExpensesManager();
		
		switch (getAction()) {
		
		case 1: expense.viewTotal();
		break;
		case 2: 
		System.out.println("Which category do you want to calculate the expenses of?");	
		Scanner askCategory = new Scanner(System.in);
		String category = askCategory.nextLine();
		expense.viewCategorizedTotal(category);
		break;
		case 3: 
		
		System.out.println("What category does this expense fall under?");
		Scanner askExpenseCategory = new Scanner(System.in);
		String expenseCategory = askExpenseCategory.nextLine();
			
		System.out.println("What do you want to call this expense?");
		Scanner askExpenseName = new Scanner(System.in);
		String expenseName = askExpenseName.nextLine();
		
		System.out.println("How much is this expense?");
		Scanner askExpenseValue = new Scanner(System.in);
		int expenseValue = askExpenseValue.nextInt();
		
		expense.addExpense(expenseName, expenseValue, expenseCategory);
		
		break;
		case 4: 
		System.out.println("Which expense do you want to remove?");
		Scanner askRemove = new Scanner(System.in);
		String categoryToRemove = askRemove.nextLine();
		expense.removeExpense(categoryToRemove);
		break;
		case 5: expense.exit();
		break;
		
		}
		
	}
	
}
