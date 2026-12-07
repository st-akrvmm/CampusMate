package academic;

public abstract class Person {
    private String name;
    private int id = 00000;
    private String email;

    public Person(String name, int newid, String email) throws InvalidDataException{
        this.name = name;
        this.email = email;
        setId(newid);
    }

    public abstract void displaySummary();

    public String getName() {
        return name;
    }

    public int getId(){
        return id;
    }

    public void setId(int newid) throws InvalidDataException{
        if(String.valueOf(newid).length() > 5){
            throw new InvalidDataException("Error! ID cannot be greater than 5");
        }
        id = newid;
    }

    public String getEmail() {
        return email;
    }
}
