package mypack;
import java.util.*;

public class ExpenseManager {

   Scanner sc = new Scanner(System.in);
    ArrayList<Expense> expenses = new ArrayList<>();

      
   public  void addFixedExpenses(double rent,double emi,double others) {

    
            expenses.add(new Expense("Others", others));
            expenses.add(new Expense("Rent", rent));
            expenses.add(new Expense("EMI", emi));
           
    }

    // Add daily purchased items 
   public void addItems(String item,double amount) {
        


            expenses.add(new Expense(item, amount));

         
        
    }

    // Calculate total expenditure
   public  double calculateTotal() {

        double total=0;

        for (Expense e : expenses) {
            total += e.amount;
        }

        return total;
    }

    // View all expenses
   public void viewAll() {

        System.out.println("\n--- All Expenditures ---");

        for (Expense e : expenses) {
            System.out.println(e.item + " - " + e.amount);
        }

        System.out.println("Total Expenditure: " + calculateTotal());
    }
}

class Expense {
    String item;
    double amount;
      Expense (String item,
    double amount)
      {
       this.item=item;
       this.amount=amount;
      }
     }
  
        
