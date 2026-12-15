import java.util.ArrayList;

public class Diary {
   private String username;
   private String password;
   private boolean isLocked;
   private  ArrayList<Entry>entries = new ArrayList<>();
   private  int id = 1;

   public Diary(String username, String password){
       this.username = username;
       this.password = password;

   }



    public void unlockDiary(String password){
        if (this.password.equals(password) && password.length() > 4) {
            isLocked = true;
        } else {
            throw new IllegalArgumentException("Incorrect password");
        }

//       isLocked = true;
    }

    public void lockedDiary() {

       isLocked = false;
    }

    public boolean islocked() {
        return isLocked;
    }


    public void createEntry(String tittle, String body) {
       Entry entry = new Entry(id, tittle, body);
        entries.add(entry);
        id++;

    }


    public int getNumberOfEntries() {
        return entries.size();
    }

    public void deleteEntry(String title, String body) {
        Entry entry = new Entry(id, title, body);
        entries.remove(entry);
   }


    public Entry findEntryById(int id) {
       Entry  result = entries.get(id);
       return result;
    }


    public void updateEntries(int id, String title, String body) {
    Entry entry = findEntryById(id);

    entry.setTitle(title);
    entry.setBody(body);
    }

    public String getUserName(){
       return username;
   }
   public String getPassword(){
       return password;
   }


    public String get(String username) {
        return username;
    }
}
