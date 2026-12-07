class ProductIterator implements Iterator<Product> {

    private ProductCollection collection;
    private int position = 0;

    public ProductIterator(ProductCollection collection) {
        this.collection = collection;
    }

    @Override
    public boolean hasNext() {
        return position < collection.size();
    }

    @Override
    public Product next() {

        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }

        return collection.getProduct(position++);
    }
}