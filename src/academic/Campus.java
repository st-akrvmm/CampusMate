package academic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import utilities.InvalidDataException;

public class Campus {
    private List<Person> people = new ArrayList<>();
    private Map<Integer, Person> peopleById = new HashMap<>();
    private Set<String> emails = new HashSet<>();

    // Adds a person unless their ID or email is already registered.
    public void addPerson(Person person) throws InvalidDataException {
        if (person == null) {
            throw new InvalidDataException("Error! Person cannot be null.");
        }

        if (peopleById.containsKey(person.getId())) {
            throw new InvalidDataException("Error! ID " + person.getId() + " already exists.");
        }

        String email = person.getEmail().toLowerCase();

        if (emails.contains(email)) {
            throw new InvalidDataException("Error! Email " + person.getEmail() + " already exists.");
        }

        people.add(person);
        peopleById.put(person.getId(), person);
        emails.add(email);
    }

    // Finds a person by ID, or returns null if there is no match.
    public Person findById(int id) {
        return peopleById.get(id);
    }

    // Gets a copy of everyone registered at the campus.
    public List<Person> getAllPeople() {
        return new ArrayList<>(people);
    }

    // Counts the people registered at the campus.
    public int getPersonCount() {
        return people.size();
    }
}

