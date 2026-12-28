public class BankAccount {
    private String ownerName;
    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        setOwnerName(ownerName);
        this.balance=0;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public void setOwnerName(String ownerName){
        if(ownerName==null||ownerName.trim().isEmpty()){
            System.out.println("Ad null ola bilmez");
        }
        else{
            this.ownerName=ownerName;
        }
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if(amount<=0){
            System.out.println("Mebleg 0 dan cox olmalidir");
        }
        else {
            balance+=amount;
        }
    }
    public void  withdraw(double amount){
        if(amount<=0){
            System.out.println("Mebleg 0 dan cox olmalidir");
        } else if (amount>balance) {
            System.out.println("Balansinizda kifayet qeder mebleg yoxdur");
        }
        else {
            balance-=amount;
        }

    }
    public void showInfo(){
        System.out.println("Hesab sahibi:"+ownerName);
        System.out.println("Hesabdaki mebleg:"+balance);
        System.out.println(("Hesab nomresi:"+accountNumber));
    }

}
