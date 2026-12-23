public class Resident {
    private int id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String houseNumber;

    public Resident(int id, String firstName, String lastName, String phoneNumber, String houseNumber){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.houseNumber = houseNumber;

    }

    public int getId(){
        return this.id;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.firstName = lastName;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }


    public void setHouseNumber(String houseNumber){
        this.houseNumber = houseNumber;
    }

    public String getFirstName(){
        return this.firstName;
    }

    public String getLastName(){
        return this.lastName;
    }

    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    public String getHouseNumber(){
        return this.houseNumber;
    }


}
