import java.util.ArrayList;
import java.util.List;

public class Order {

    private static int order_count = 0;

    private int id;

    private ArrayList<Product> products;

    IDeliveryMethod delivery_method;
    IPaymentMethod payment_method;
    IDiscount discount;

    public Order(
            IDeliveryMethod delivery_method,
            IPaymentMethod payment_method,
            IDiscount discount
    ) {
        id = order_count++;
        products = new ArrayList<>();
        this.delivery_method = delivery_method;
        this.payment_method = payment_method;
        this.discount = discount;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public void removeProduct(Product product){
        products.remove(product);
    }

    @Override
    public String toString(){
        return "ORDER #" + id;
    }

    public String toStringFullDescription(){
        StringBuilder result = new StringBuilder(toString()).append('\n');
        result.append("PAYMENT: ").append(payment_method.toString()).append('\n');
        result.append("DELIVERY: ").append(delivery_method.toString()).append('\n');
        result.append("PRODUCTS:\n");
        for(Product product : products){
            result.append(product.toString()).append('\n');
        }
        result.append("DISCOUNT: ").append(discount.toString()).append('\n');
        result.append("TOTAL: ").append(PriceCalculator.calculateOrderTotalPrice(this)).append('\n');
        return result.toString();
    }


}
