package academic;

public abstract class Person {
    private String name;
    private int id;
    private String email;

    public Person(String name, int newid, String email) throws InvalidDataException{
        this.name = name;
        this.email = email;
        setId(newid);
    }

    // Overloaded constructor
    public Person(String name, String email) throws InvalidDataException {
        this(name, 00000, email); // Added the default ID (10000) in the middle
    }

    // Abstract method //
    public abstract void displaySummary();

    public String getName() {
        return name;
    }

    public int getId(){
        return id;
    }

    public void setId(int newid) throws InvalidDataException {
        if (newid < 0 || String.valueOf(newid).length() != 5) {
            throw new InvalidDataException("Error! ID must be a positive 5-digit number.");
        }
        id = newid;
    }

    public String getEmail() {
        return email;
    }

}
