package academic;

public class Lecturer extends Person{
    String email;


    public Lecturer(String name, String email, int id) {
        super(name, id);

        this.email = email;

    }

    @Override
    public void displaySummary() {

    }
}
