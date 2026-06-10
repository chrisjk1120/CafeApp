package se.lexicon;
import java.util.List;
import java.util.ArrayList;
public class CafeApp
{
    List<Customer> customers= new ArrayList<>();
    public CafeApp() {
        while(true) {
            String customerName="";
            Customer customer = new Customer("");
            customers.add(customer);
            customer=null;
            IO.print("Next customer name (or 'done' to close): ");
            customerName=IO.readln();
            if(customerName.equalsIgnoreCase("done")){
                break;
            } else {
                customer = new Customer(customerName);
            }
            }

        IO.println("===============================");
        IO.println("\t\t\t\tEND OF DAY REPORT");
                IO.println("===============================");
        IO.println("Customers Served:\t\t\t " + customers.size());
        IO.println("Total revenue \t\t: " + calcCafeRevenue() );
        }
    private double calcCafeRevenue(){
        double dailyTotal=0.0;
        for(Customer customer : this.customers){
            dailyTotal+=customer.customerTotal;

        }
        return dailyTotal;
    }




}

