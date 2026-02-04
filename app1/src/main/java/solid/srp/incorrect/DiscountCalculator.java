package solid.srp.incorrect;

public class DiscountCalculator {
    public double calculateDiscount(String custType, double amt) {
        if(custType.equals("Regular")) {
            return amt*(0.1);
        }
        else if(custType.equals("Premium")) {
            return amt*0.2;
        }
        return 0;
    }

    public static void main(String[] args) {
        DiscountCalculator discountCalculator = new DiscountCalculator();

        System.out.println("Regular Customer discount is "+discountCalculator.calculateDiscount("Regular", 1200));
        System.out.println("Premium Customer discount is "+discountCalculator.calculateDiscount("Premium", 1200));

    }
}