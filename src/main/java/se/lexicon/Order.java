package se.lexicon;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
public class Order {
    List<Product> orders = new ArrayList<>();
    double orderTotal=0.0;
    public Order()
    {

    }



    public void takeOrder()
    {
        // Code to print menu and logic to handle if the customer is leaving to show receipt.
        IO.println("====================");
        IO.println("\t\tLexicon Cafe");
        IO.println("====================");
        Products products = new Products();
        products.printMenu();
        while(true)
        {
            int selection=0;
            IO.println("Please make a selection. Enter 999 show receipt");
            Scanner input = new Selection();
            selection=input.nextInt();
            /* Rules
                1) Check if the product exists
                2) Check if 999 is entered to show receipt.
             */
            int amount = 0;
            if(selection == 999) {
                break;
            } else if (Products.products.size()-1 < selection) { // 11 because the index starts at zero.
                IO.println("This product does not exist");
                break;
            } else {

                    Product currentProduct = Products.products.get(selection);
                    IO.print("How many of \""+currentProduct.itemName+"\" do you want? ");
                    currentProduct.itemAmount = Integer.parseInt(IO.readln(""));
                    orders.add(currentProduct);
                    orderTotal+=(currentProduct.itemAmount*currentProduct.itemPrice);
                products.printMenu();
            }
        }
        products=null;
    }

}
