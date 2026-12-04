package academic;

public class Lecturer extends Person{


    public Lecturer(String name, int id, String email) {
        super(name, id, email);


    }


    @Override
    public void displaySummary() {
        System.out.println("Lecturer's name: " + name + "\n" +  " ID: " + id + "\n" + " Email: " + email);

    }
}
