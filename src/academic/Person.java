package academic;

import utilities.InvalidDataException;

public abstract class Person {
    private String name;
    private int id;
    private String email;

    public Person(String name, int id, String email) throws InvalidDataException{
        setName(name);
        setEmail(email);
        setId(id);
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

    public void setId(int id) throws InvalidDataException {
        if (id < 0 || String.valueOf(id).length() != 9) {
            throw new InvalidDataException("Error! ID must be a positive 9-digit number.");
        }
        this.id = id;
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