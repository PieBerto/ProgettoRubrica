package Entity;

import DTO.PersonInfo;

public class Person {
    private static int ID_GENERATOR = 1;
    private final int id;
    private String name;
    private String surname;
    private String address;
    private String phone;
    private int age;



    public Person(String name, String surname, String address, String phone, int age) {
        this.id = ID_GENERATOR;
        ID_GENERATOR += 1;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.phone = phone;
        this.age = age;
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

}
