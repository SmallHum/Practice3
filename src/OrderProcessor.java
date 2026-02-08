public class OrderProcessor {
    public static void processOrder(Order order, INotification notification){
        double total_order_price = PriceCalculator.calculateOrderTotalPrice(order);
        order.payment_method.processPayment(total_order_price);
        notification.sendNotification(" STARTING DELIVERY OF " + order.toString() +  ".");
        order.delivery_method.deliverOrder(order);
        notification.sendNotification(order.toString() + " WAS SUCCESSFULLY DELIVERED.");
    }
}
