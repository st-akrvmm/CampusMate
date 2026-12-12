package finance;

public class FinanceTest {
    public static void main(String[] args) {
        FinanceManager manager = new FinanceManager();

        try {
            manager.addExpense(null);
        }
        catch (FinanceException e) {
            System.out.println("Error:" + e.getMessage());
        }
    }
}
