package Factory;

import DTO.PersonInfo;
import Entity.Person;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.*;

public class PersonFactory {
    private static ArrayList<Person> people = new ArrayList<>();
    private static File file = new File("save.txt");

    static{
        if (!file.exists()) {
            try {
                boolean created = file.createNewFile();
                if (!created) {
                    throw new IOException("Unable to create file");
                }
            } catch (java.io.IOException e) {
                System.err.println("Error creating file: " + e.getMessage());
            }
        }
        load();
    }


    private static void load() {
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(";");
                if (parts.length == 5) {
                    people.add(new Person(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4])));
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading file: " + e.getMessage());
        }
    }
    private static void save(List<Person> people) {
        try (PrintStream out = new PrintStream(file)) {
            for (Person person : people) {
                String line = person.toString();
                out.println(line);
            }
        } catch (Exception e) {
            System.err.println( "Error saving file: " + e.getMessage());
        }
    }
    public static List<PersonInfo> getPeopleInfo() {
        return people.stream().map(Person::toPersonInfo).toList();
    }
    public static PersonInfo createPerson(String name, String surname, String address, String phone, int age){
        Person  person = new Person(name, surname, address, phone, age);
        people.add(person);
        save(people);
        return person.toPersonInfo();
    }
    public static PersonInfo editPerson(PersonInfo pf){
        Optional<Person> found = people.stream().filter(p -> p.getId() == pf.id()).findFirst();
        if(found.isPresent()) {
            Person p = found.get();
            p.setName(pf.name());
            p.setSurname(pf.surname());
            p.setAddress(pf.address());
            p.setPhone(pf.phone());
            p.setAge(pf.age());
            save(people);
            return p.toPersonInfo();
        } else {
            throw new RuntimeException("Person not found");
        }
    }
    public static void deletePerson(int id){
        people.removeIf(p -> p.getId() == id);
        save(people);
    }
    public static PersonInfo getPersonInfo(int id) {
        return people.stream().filter(p -> p.getId() == id).findFirst().map(Person::toPersonInfo).orElse(null);
    }
}
