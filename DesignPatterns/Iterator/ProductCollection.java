import java.util.ArrayList;
import java.util.List;

class ProductCollection implements Aggregate<Product> {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public Product getProduct(int index) {
        return products.get(index);
    }

    public int size() {
        return products.size();
    }

    @Override
    public Iterator<Product> createIterator() {
        return new ProductIterator(this);
    }
}
// Concrete Aggregator