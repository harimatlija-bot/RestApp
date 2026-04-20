import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products;
    private double total;
    private Waiter waiter;

    public Order(Waiter waiter) {
        this.products = new ArrayList<>();
        this.total = 0.0;
        this.waiter = waiter;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotal() {
        return total;
    }

    public Waiter getWaiter() {
        return waiter;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void calcTotal() {
        total = 0.0;
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            total += p.getCmim();
        }
    }
}
