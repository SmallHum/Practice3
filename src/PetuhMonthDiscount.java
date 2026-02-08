public class PetuhMonthDiscount implements IDiscount{
    public double calculateDiscount(double amount){
        return amount * (1.0 - 0.2);
    }
    public String toString(){
        return "PETUH MONTH";
    }
}
