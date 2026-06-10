package se.lexicon;

public class Customer {
    String customerName="";
    Order order;
    boolean loyalCustomer=false;
    double customerTotal=0.0;
    public Customer(String name)
    {

        order = new Order();
        if(name=="") {
            IO.print("Welcome! What is your name?");
            this.customerName = IO.readln();
            IO.println("Hi " + this.customerName + "!");
        } else {
            this.customerName = name;
        }
            boolean doLoop=true;
            while(doLoop){
                IO.println("Do you have a membership (yes/no)");

                String input=IO.readln();
                switch(input.toLowerCase()){
                    case "yes":
                        loyalCustomer=true;
                        doLoop=false;
                        break;
                        case "no":
                        loyalCustomer=false;
                        doLoop=false;
                        break;
                    default:
                        IO.println("Choose yes or no");

                }
            }



                IO.println(" Here is our menu:");
        order.takeOrder();
        printCustomerReceipt();

    }

    public void printCustomerReceipt() {

        double subTotal = 0.0;
        IO.println("==============================");
        IO.println("      LEXICON CAFE");
        IO.println("==============================");
        IO.println("Customer:\t\t\t\t" + customerName);
        double lineTotal = 0.0;

        for (Product product : order.orders) {
            lineTotal = (product.itemAmount * product.itemPrice);
            IO.println("Item: \t" + product.itemName + " x " + product.itemAmount + "=" + lineTotal);
            subTotal += lineTotal;

        }
        IO.println("Subtotal:\t\t" + subTotal);

        // Discount=15% if member, 10% if subTotal > 150
        double discount = 0.0;
        double vat = 0.0;
        if (loyalCustomer) {
            discount = subTotal * 0.15;
        } else if (subTotal > 150) {
            discount = subTotal * 0.1;
        }
        vat = (subTotal - discount)*0.12;
        customerTotal = (subTotal - discount + vat);

        IO.println("Discount:\t\t-" + discount);
        IO.println("VAT:" + vat);
        IO.println("------------------------------");

        IO.println("TOTAL:\t\t\t\t\t" + customerTotal);
        IO.println("------------------------------");
        IO.println("==============================");
        IO.println("Thank you, " + customerName);
        IO.println("See you next time!");
        IO.println("==============================");
    }
}
