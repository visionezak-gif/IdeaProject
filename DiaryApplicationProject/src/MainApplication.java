import java.util.Scanner;

public class MainApplication {


    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);


        Diaries diaries = new Diaries();

        String displaySource = """
                 ----------------------------------------
                 1. Create Diary
                 2. Unlock Diary
                 3. Create Entry
                 4. Delete Entry
                 5. Find Entry by ID
                 6. Update Entry
                 0. Exit
                 ----------------------------------------
                 Select one Option:
                """;
                
                while(true){
        System.out.println(displaySource);
        int mainMenuChoice = input.nextInt();
        input.nextLine();

			
			
        switch (mainMenuChoice) {
            case 1: {System.out.println("Enter user name: ");
                    String username = input.nextLine();

                    System.out.println("Enter Your password, at least 4 characters: ");
                    String password = input.nextLine();
                diaries.add(username, password);

                System.out.println("Diary created successfully!");}
//            System.out.println(displaySource);
                break;

            case 2:{
                    System.out.println("Enter username: ");
                    String username = input.nextLine();

                    System.out.println("Enter Correct password ");
                    String password = input.nextLine();

                Diary diary = diaries.findByUsername(username);
                diary.unlockDiary(password);

                System.out.println("Diary unlocked successfully!");}
                break;

            case 3: {System.out.println("Enter entry title:");
                String title = input.nextLine();

                System.out.println("Write your entry:");
                String body = input.nextLine();

                System.out.println("Enter your username:");
                String username = input.nextLine();

                Diary diary = diaries.findByUsername(username);

                diary.createEntry(title, body);

                System.out.println("Entry created successfully!");
            }break;

        }
        
    }
 }

}
