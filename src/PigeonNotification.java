public class PigeonNotification implements INotification{
    public void sendNotification(String message){
        System.out.printf("SENDING WITH A PIGEON. CONTENT: \n%s\n", message);
    }
}
