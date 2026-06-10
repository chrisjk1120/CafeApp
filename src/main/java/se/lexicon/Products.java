package se.lexicon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Products
{
    List<Product> products = new ArrayList<>();
    public Products(){
        IO.println("Inside products init");
        populateProducts(); // Create the menu
    }

    public void populateProducts()
    {
        IO.print("inside populate menu");
        addProduct("Espresso",25.00);
        addProduct("Cappuccino",35.00);
        addProduct("Latte",40);
        addProduct("Croissant",30);
        addProduct("Sandwich",55);
    }

    void addProduct(String itemName,double itemPrice)
    {
        Product product = new Product();
        product.itemName=itemName;
        product.itemPrice=itemPrice;
        this.products.add(product);

    }

    public void printMenu() {
        int counter=1;
        for(Product product : this.products){
            IO.println(counter+") " + product.itemName + "\t\t"+product.itemPrice +"SEK");
        }
    }
}


