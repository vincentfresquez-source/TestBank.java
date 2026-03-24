public class TestBank {



    public static void main(String[] args) {



        // Create Checking Account

        CheckingAccount account = new CheckingAccount();



        // Set account info

        account.setFirstName("James");

        account.setLastName("Dundee");

        account.setAccountID(102345);



        // Test deposits

        account.deposit(200);

        account.deposit(150);



        // Test normal withdrawal

        account.withdrawal(500);



        // Test overdraft

        account.processWithdrawal(500);



        // Display account info

        account.accountSummary();

        account.displayAccount();

    }

}