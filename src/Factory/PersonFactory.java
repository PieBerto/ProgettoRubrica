package Factory;

import DTO.PersonInfo;
import Entity.Person;

import java.io.File;
import java.util.*;

public class PersonFactory {
    private static final ArrayList<Person> people = new ArrayList<>();

    static{
        load();
    }

    private static void load() {
        File dir = new File("informazioni");
        File[] directoryListing = dir.listFiles();
        if (directoryListing != null) {
            for (File child : directoryListing) {
                if (child.isFile()) {
                    try (Scanner scanner = new Scanner(child)) {
                        String line = scanner.nextLine();
                        String[] parts = line.split(";");
                        if (parts.length == 5) {
                            people.add(new Person(parts[0], parts[1], parts[2], parts[3], Integer.parseInt(parts[4])));
                        }
                    } catch (java.io.FileNotFoundException e) {
                        System.err.println("File not found exception: " + e.getMessage());
                    }
                }
            }
        }
    }
    private static void save() {
        for (Person p : PersonFactory.people) {
            p.save();
        }
    }
    public static List<PersonInfo> getPeopleInfo() {
        return people.stream().map(Person::toPersonInfo).toList();
    }
    public static PersonInfo createPerson(String name, String surname, String address, String phone, int age){
        Person  person = new Person(name, surname, address, phone, age);
        people.add(person);
        save();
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
            save();
            return p.toPersonInfo();
        } else {
            throw new RuntimeException("Person not found");
        }
    }
    public static void deletePerson(int id){
        Person person = people.stream().filter(p -> p.getId() == id).findFirst().get();
        person.getFile().delete();
        people.remove(person);
    }
    public static PersonInfo getPersonInfo(int id) {
        return people.stream().filter(p -> p.getId() == id).findFirst().map(Person::toPersonInfo).orElse(null);
    }
}
