package se.lexicon;

public class Customer {
    String customerName='';
    //Order='';
    public void Customer()
    {

        IO.print("Welcome! What is your name?");
        this.customerName=IO.readln();
        IO.print("Hi " + this.customerName + "! Here is our menu:");



    }
}
