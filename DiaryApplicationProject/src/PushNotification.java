public class PushNotification extends Notification {
    private String body;
    private String pushNotification;
    @Override
    public void sendMessage(String body){
        this.body =  body;
        System.out.println("Message sent Via push Notification");
    }

//    public void getReciever(String pushNotification){
//        this.pushNotification=pushNotification;
//
//    }
}
