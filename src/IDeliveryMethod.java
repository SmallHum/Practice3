public interface IDeliveryMethod {
    void deliverOrder(Order order);
    @Override
    String toString();
}
