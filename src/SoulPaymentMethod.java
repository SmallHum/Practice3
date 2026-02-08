public class SoulPaymentMethod implements IPaymentMethod{
    public void processPayment(double amount){
        System.out.printf("PAYING %.2f DOLLARS WITH SOUL\n", amount);
    }
    public String toString(){
        return "SOUL";
    }
}
