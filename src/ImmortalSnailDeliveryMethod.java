public class ImmortalSnailDeliveryMethod implements IDeliveryMethod{
    public void deliverOrder(Order order){
        System.out.println("DELIVERING ORDER WITH AN IMMORTAL SNAIL");
    }
    public String toString(){
        return "IMMORTAL SNAIL";
    }
}
