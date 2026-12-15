public class SMS extends Notification {
 private String body;
 private String name;
 private String email;
 private String number;

// SMS sms = new SMS(String body);

    @Override
    public  void sendMessage(String body){
       this.body = body;

        System.out.println("Message sent via SMS");
    }

//    public void getReciever(String number){
//        this.number = number;
//
//        }


}

