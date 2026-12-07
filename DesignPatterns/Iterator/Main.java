public class Main {

    public static void main(String[] args) {

        ProductCollection collection = new ProductCollection();

        collection.addProduct(new Product("Laptop"));
        collection.addProduct(new Product("Mobile"));
        collection.addProduct(new Product("Headphones"));
        collection.addProduct(new Product("Keyboard"));

        Iterator<Product> iterator = collection.createIterator();

        while (iterator.hasNext()) {

            Product product = iterator.next();

            System.out.println(product.getName());
        }
    }
}