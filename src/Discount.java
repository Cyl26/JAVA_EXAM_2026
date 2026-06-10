public class Discount {

    private String discountName;
    private double discountPercent;

    public Discount(String discountName, double discountPercent) {
        this.discountName = discountName;
        this.discountPercent = discountPercent;
    }

    public String getDiscountName() {
        return discountName;
    }

    public void setDiscountName(String discountName) {
        this.discountName = discountName;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public String toString() {
        return "Discount{" +
                "discountName :'" + discountName + '\'' +
                ", discountPercent :" + discountPercent +
                '}';
    }
}
