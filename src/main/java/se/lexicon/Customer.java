package se.lexicon;

public class Customer {
    String customerName="";
    //Order='';
    public Customer()
    {

        Products products = new Products();
        IO.print("Welcome! What is your name?");
        this.customerName=IO.readln();
        IO.println("Hi " + this.customerName + "! Here is our menu:");
        // Why is this menu not printing?
        IO.println("====================");
        IO.println("\t\tLexicon Cafe");
        IO.println("====================");

        products.printMenu();



    }
}
