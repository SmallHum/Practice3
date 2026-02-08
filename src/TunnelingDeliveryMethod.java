public class TunnelingDeliveryMethod implements IDeliveryMethod{
    public void deliverOrder(Order order){
        System.out.println("DELIVERING ORDER THROUGH TUNNELING");
    }
    public String toString(){
        return "TUNNELING";
    }
}
