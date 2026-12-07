package academic;

public abstract class Person {
    private String name;
    private int id;
    private String email;

    public Person(String name, int newid, String email) throws InvalidDataException{
        setName(name);
        setEmail(email);
        setId(newid);
    }

    // Abstract method //
    public abstract void displaySummary();

    public String getName() {
        return name;
    }

    public void setName(String newName) throws InvalidDataException {
        if (newName == null || newName.trim().isEmpty()) {
            throw new InvalidDataException("Error! Name cannot be empty.");
        }
        name = newName.trim();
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

    public void setEmail(String newEmail) throws InvalidDataException {
        if (newEmail == null || newEmail.trim().isEmpty()) {
            throw new InvalidDataException("Error! Email cannot be empty.");
        }

        String cleaned = newEmail.trim();

        if (!cleaned.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.-]+$")) {
            throw new InvalidDataException("Error! Email must look like name@example.com.");
        }

        email = cleaned;
    }

}