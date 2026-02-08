public class PriceCalculator {
    public static double calculateOrderTotalPrice(Order order){
        double sum = 0.0;
        for(Product product : order.getProducts()){
            sum += product.price;
        }
        return order.discount.calculateDiscount(sum);
    }
}
