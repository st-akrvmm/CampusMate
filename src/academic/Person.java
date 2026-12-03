package academic;

public abstract class Person {
    private String name;
    private String email;
    private String id;

    public Person(String name, String email, String id){
        this.name = name;
        this.email = email;
        this.id = id;
    }
}
