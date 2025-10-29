package programmer.zaman.now.data;

public class ProductApp {
    public static void main(String[] args) {

        Product app = new Product("Apple", 12000000);

        System.out.println("Product name is " + app.name);
        System.out.println("Product  price is " + app.price);

        System.out.println(app);

        Product app2 = new Product("Apple", 12000000);
        System.out.println(app.equals(app2));
        System.out.println(app.hashCode() == app2.hashCode());
    }
}
