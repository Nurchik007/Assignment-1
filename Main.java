public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("111", 1000, "Savings");
        BankAccount acc2 = new BankAccount("222", 500, "Checking");
        Customer c1 = new Customer("C1", "Alice", "alice@mail.com", acc1);
        Customer c2 = new Customer("C2", "Bob", "bob@mail.com", acc2);
        Bank bank = new Bank("MyBank");
        bank.addCustomer(c1);
        bank.addCustomer(c2);
        bank.showCustomers();
        if (acc1.getBalance() > acc2.getBalance()) {
            System.out.println(c1.name + " richer than " + c2.name);
        } else {
            System.out.println(c2.name + " richer than " + c1.name);
        }
    }
}
