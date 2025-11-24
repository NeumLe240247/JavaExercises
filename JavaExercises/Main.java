public class Main {
    public static void main(String[] args) {
        System.out.println("Hier können die einzelnen Klassen getestet werden.");

        Book book = new Book();
        book.title = "Java lernen";
        book.author = "Max Mustermann";
        System.out.println("Buch: " + book.title + ", Autor: " + book.author);

        BankAccount account = new BankAccount();
        account.owner = "Anna";
        account.balance = 1000;
        System.out.println("Kontoinhaber: " + account.owner + ", Kontostand: " + account.balance);
    }
}