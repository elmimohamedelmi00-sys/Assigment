public class prodcuTes {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "Laptop", 1200.00, 10);  // 10% off

        Product p2 = new Product("P002", "Headphones", 300.00, 20); // 20% off

        printBreakdown(p1);

        System.out.println();

        printBreakdown(p2);

    }

    private static void printBreakdown(Product p) {

        double original = p.getPrice();

        double afterDiscount = p.priceAfterDiscount();

        double finalWithVat = p.finalPrice();



        System.out.printf("%s (ID: %s)%n", p.getName(), p.getId());

        System.out.printf("Original price: %.2f%n", original);

        System.out.printf("Price after %.0f%% discount: %.2f%n", p.getDiscount(), afterDiscount);

        System.out.printf("Final price with 5%% VAT: %.2f%n", finalWithVat);
    }
}
