public class Computer {
    // Chỉ giá gốc
    public double calculatePrice(double basePrice) {
        System.out.println("Formula: Base Price only");
        return basePrice;
    }

    // Giá gốc + Thuế
    public double calculatePrice(double basePrice, double tax) {
        System.out.println("Formula: Base Price + Tax");
        return basePrice + tax;
    }

    // Giá gốc + Thuế - Giảm giá
    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("Formula: Base Price + Tax - Discount");
        return basePrice + tax - discount;
    }
}