package Capgemini.Day4.q10;

public class User{
    private final int id;
    private String name;
    public User(String name){
        this.id=IDGenerator.nextId();
        this.name=name;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}
