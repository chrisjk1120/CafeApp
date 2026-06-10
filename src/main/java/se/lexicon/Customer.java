package se.lexicon;

public class Customer {
    String customerName="";
    Order order;
    public Customer()
    {

        order = new Order();

        IO.print("Welcome! What is your name?");
        this.customerName=IO.readln();
        IO.println("Hi " + this.customerName + "! Here is our menu:");
        order.takeOrder();




    }
}
