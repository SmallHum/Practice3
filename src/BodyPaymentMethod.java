public class BodyPaymentMethod implements IPaymentMethod{
    public void processPayment(double amount){
        System.out.printf("PAYING %.2f DOLLARS WITH BODY\n", amount);
    }
    public String toString(){
        return "BODY";
    }
}
