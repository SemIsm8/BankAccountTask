public class Main {
    public static void main(String[] args) {
        BankAccount account=new BankAccount("8585","Sem8");
        account.showInfo();

        account.deposit(1000);
        account.deposit(210);
        account.withdraw(322);
        account.showInfo();




    }
}