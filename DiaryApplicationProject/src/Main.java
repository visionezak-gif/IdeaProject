import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String selectMessageType = """
                ----------------------------------
                1. Send Message via SMS
                2. Send Message via Email
                3. Send Message via Push Notification
                ----------------------------------
                """;
        System.out.println(selectMessageType);

        int choice = input.nextInt();
        input.nextLine();
        SMS sms = new SMS();
        Email email = new Email();
        PushNotification pushNotification = new PushNotification();


        switch (choice) {
            case 1: {
                System.out.println("Type message content here: ");
                String body = input.nextLine();
                sms.sendMessage(body);

              }
            System.out.println(selectMessageType);
            break;

            case 2: {System.out.println("Type message content here: ");
                String content = input.nextLine();
                email.sendMessage(content);

              }
            System.out.println(selectMessageType);
            break;

            case 3: {System.out.println("Type message content here: ");
                String content = input.nextLine();
                pushNotification.sendMessage(content);
               }
            System.out.println(selectMessageType);
            break;

        }
    }
}
