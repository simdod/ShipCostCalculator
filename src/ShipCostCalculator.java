
import java.util.Scanner;
public class ShipCostCalculator
{
    // Declare variables
    // num itemPrice, num shippingCost, num totalPrice

    // User prompt
    // OUTPUT "Enter the price of the item: "
    // INPUT itemPrice

    // Conditionals
    //IF itemPrice >= 100 THEN
        // shippingCost = 0
    // ELSE
        // shippingCost = itemPrice * 0.02
    // END IF

    // Total price
    // totalPrice = itemPrice + shippingCost

    // Output results
    // OUTPUT "Shipping cost is: " + shippingCost
    // OUTPUT "Total price is: " + totalPrice
    //return
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        double price = 0;
        double shipping = 0;
        double total = 0;

        System.out.print("Enter the item price: ");
        if (in.hasNextDouble())
        {
            price = in.nextDouble();
            in.nextLine();
            if (price >= 100)
            {
                shipping = 0;

            }
            else
            {
                shipping = price * 0.02;
            }
            total = price + shipping;
            System.out.println("Shipping cost: $" + shipping);
            System.out.println("Total price: $" + total);

        }
        else
        {
            String trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
        }
    }
}