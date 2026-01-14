package Entity;

import DTO.PersonInfo;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;

public class Person {
    private static int ID_GENERATOR = 1;
    private final int id;
    private String name;
    private String surname;
    private String address;
    private String phone;
    private int age;
    private final File file;



    public Person(String name, String surname, String address, String phone, int age) {
        this.id = ID_GENERATOR;
        ID_GENERATOR += 1;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.phone = phone;
        this.age = age;
        this.file = new File("informazioni/persona" +this.id+".txt");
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
    }

    public PersonInfo toPersonInfo() {
        return new PersonInfo(id, name, surname, address, phone, age);
    }

    @Override
    public String toString(){
        return name+";"+surname+";"+address+";"+phone+";"+Integer.toString(age);
    }

    public int getId(){
        return this.id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSurname(String surname){
        this.surname = surname;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public String getSurname() {
        return surname;
    }
    public String getAddress() {
        return address;
    }
    public String getPhone() {
        return phone;
    }
    public int getAge() {
        return age;
    }
    public File getFile(){
        return this.file;
    }
    public void save(){
        try (PrintStream out = new PrintStream(file)) {
            String line = this.toString();
            out.println(line);
        } catch (Exception e) {
            System.err.println( "Error saving file: " + e.getMessage());
        }
    }
}