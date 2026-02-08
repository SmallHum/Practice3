public class ValentinesDiscount implements IDiscount{
    public double calculateDiscount(double amount){
        return amount * (1.0 - 0.05);
    }
    public String toString(){
        return "VALENTINES";
    }
}
