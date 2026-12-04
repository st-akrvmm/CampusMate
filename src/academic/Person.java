package academic;

public abstract class Person {
    String name;
    int id;
    String email;

    public Person(String name, int id, String email){
        this.name = name;
        this.id = id;
        this.email = email;
    }

    public abstract void displaySummary();
}
