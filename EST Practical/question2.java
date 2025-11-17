
class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getDetails() {
        return "Product Name: " + name + ", Price: " + price;
    }
}


class Electronics extends Product {
    private int warrantyInMonths;

    public Electronics(String name, double price, int warrantyInMonths) {
        super(name, price);
        this.warrantyInMonths = warrantyInMonths;
    }

    @Override
    public String getDetails() {
        return "Electronics: " + name + " | Price: " + price +
               " | Warranty: " + warrantyInMonths + " months";
    }
}

class Clothing extends Product {
    private String size;
    private String material;

    public Clothing(String name, double price, String size, String material) {
        super(name, price);
        this.size = size;
        this.material = material;
    }

    @Override
    public String getDetails() {
        return "Clothing: " + name + " | Price: " + price +
               " | Size: " + size + " | Material: " + material;
    }
}

public class ShoppingDemo {
    public static void main(String[] args) {
        Product p1 = new Electronics("Laptop", 75000, 24);
        Product p2 = new Clothing("T-Shirt", 799, "L", "Cotton");

        // Polymorphism: Same method call, different outputs
        System.out.println(p1.getDetails());
        System.out.println(p2.getDetails());
    }
}
