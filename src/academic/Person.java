package academic;

public abstract class Person {
    String name;
    int id;

    public Person(String name, int id){
        this.name = name;
        this.id = id;
    }

    void displaySummary(){
        System.out.println("Student name: " + name + " ID: " + id);
    }

}
