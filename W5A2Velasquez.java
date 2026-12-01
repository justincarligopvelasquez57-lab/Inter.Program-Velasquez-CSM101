package velasquez_project;
import java.util.Scanner;
public class W5A2Velasquez {
	public class DiscountCalculator {

	    public static double calculateDiscount(double price) {
	        double discountAmount = price * 0.05;
	        return price - discountAmount;
	    }
	    
	    
	    
	    public static double calculateDiscount(double price, double discountRate) {
	        double discountAmount = price * (discountRate / 100);
	        return price - discountAmount;
	    }

	   
	    public static double calculateDiscount(double price, double discountRate, boolean isMember) {
	        double totalRate = discountRate;
	        
	        if (isMember) {
	            totalRate += 2.0; 
	        }
	        
	        double discountAmount = price * (totalRate / 100);
	        return price - discountAmount;
	    }

	    public static void main(String[] args) {
	        double itemPrice = 1000.0;

	        
	        double finalPrice1 = calculateDiscount(itemPrice);
	        System.out.println("Final price (5% default discount): " + finalPrice1);

	     
	        double finalPrice2 = calculateDiscount(itemPrice, 15.0);
	        System.out.println("Final price (15% discount): " + finalPrice2);

	        
	        double finalPrice3 = calculateDiscount(itemPrice, 15.0, true);
	        System.out.println("Final price (15% + 2% member discount): " + finalPrice3);
	    }
	}

}
