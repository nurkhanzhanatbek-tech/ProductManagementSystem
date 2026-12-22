public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Gaming Laptop");
        products[0].setCategory("Electronics");
        products[0].setPrice(529900);

        products[1] = new Product("Office Chair", "Furniture", 75000);

        products[2] = new Product();
        products[2].setName("Java Programming Book");
        products[2].setCategory("Books");
        products[2].setPrice(12000);

        products[3] = new Product("Wireless Mouse", "Accessories", 8500);

        products[4] = new Product("Smartphone", "Electronics", 280000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}
