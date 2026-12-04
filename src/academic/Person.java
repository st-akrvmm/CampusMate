package academic;

public abstract class Person {
    String name;
    String email;
    String id;

    public Person(String name, String email, String id){
        this.name = name;
        this.email = email;
        this.id = id;
    }
}
