public class Email extends Notification {
private String body;
private String email;
    @Override
    void sendMessage(String body) {
        this.body = body;
        System.out.println("Message sent via Email");
    }

//    public void getReciever(String email){
//        this.email=email;
//
//        }


    }
