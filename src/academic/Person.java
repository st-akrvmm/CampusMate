package academic;

import utilities.InvalidDataException;

public abstract class Person {
    private String name;
    private int id;
    private String email;

    // Creates a person after checking their basic details.
    public Person(String name, int id, String email) throws InvalidDataException{
        setName(name);
        setEmail(email);
        setId(id);
    }

    // Prints the details specific to this type of person.
    public abstract void displaySummary();

    // Gets this person's name.
    public String getName() {
        return name;
    }

    // Checks and updates this person's name.
    public void setName(String newName) throws InvalidDataException {
        if (newName == null || newName.trim().isEmpty()) {
            throw new InvalidDataException("Error! Name cannot be empty.");
        }
        name = newName.trim();
    }

    // Gets this person's ID.
    public int getId(){
        return id;
    }

    // Checks and updates this person's 9-digit ID.
    public void setId(int id) throws InvalidDataException {
        if (id < 0 || String.valueOf(id).length() != 9) {
            throw new InvalidDataException("Error! ID must be a positive 9-digit number.");
        }
        this.id = id;
    }

    // Gets this person's email address.
    public String getEmail() {
        return email;
    }

    // Checks and updates this person's email address.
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
