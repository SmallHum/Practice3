public class Main {
    public static void main(String[] args) {
        // вавилон
        INotification notification_1 = new TheGreatWallOfChinaTorchNotification();
        INotification notification_2 = new PigeonNotification();

        Product p1 = new Product("rocket fuel 56000 litters", 3545);
        Product p2 = new Product("diamond sword real", 434.534);
        Product p3 = new Product("my ego", 594385);

        IDeliveryMethod delivery_method_1 = new ImmortalSnailDeliveryMethod();
        IPaymentMethod payment_method_1 = new BodyPaymentMethod();
        IDiscount discount_1 = new PetuhMonthDiscount();

        Order order1 = new Order(delivery_method_1, payment_method_1, discount_1);
        order1.addProduct(p1);
        order1.addProduct(p2);
        order1.addProduct(p3);
        System.out.println(order1.toStringFullDescription());

        Product p4 = new Product("suxariki 3 korochki holodec i hren", 100);
        Product p5 = new Product("keril", 200);
        Product p6 = new Product("keril", 200);

        IDeliveryMethod delivery_method_2 = new TunnelingDeliveryMethod();
        IPaymentMethod payment_method_2 = new SoulPaymentMethod();
        IDiscount discount_2 = new ValentinesDiscount();

        Order order2 = new Order(delivery_method_2, payment_method_2, discount_2);
        order2.addProduct(p4);
        order2.addProduct(p5);
        order2.addProduct(p6);
        System.out.println(order2.toStringFullDescription());

        OrderProcessor.processOrder(order1, notification_1);
        System.out.println();
        OrderProcessor.processOrder(order2, notification_2);
    }
}