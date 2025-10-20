public class Product {
    private final String id;

    private final String name;

    private final double price;

    private final double discount;

    public Product(String id, String name, double price, double discount) {

        this.id = id;

        this.name = name;

        this.price = price;

        this.discount = discount;

    }


    public String getId()       { return id; }

    public String getName()     { return name; }

    public double getPrice()    { return price; }

    public double getDiscount() { return discount; }

    public double priceAfterDiscount() {

        return price * (1 - discount / 100.0);

    }

    public double finalPrice() {

        return priceAfterDiscount() *1.05;
    }
}
