package solid.ocp.correct;

public class DiscountCalculator {
    public double calculateDiscount(Discount discount,double amt){
        return discount.calculate(amt);
    }

    public static void main(String[] args) {
        Discount regular=new RegularDiscount();
        Discount premimum=new PremiumDiscount();
        DiscountCalculator discountCalculator=new DiscountCalculator();
        System.out.println("Regular"+discountCalculator.calculateDiscount(
                regular,2000));

    }
}
