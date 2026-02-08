public interface IPaymentMethod {
    void processPayment(double amount);
    @Override
    String toString();
}
