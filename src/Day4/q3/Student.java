package Capgemini.Day4.q3;

public class Student {
    private final int id;
    private String name;
    public Student(int id){
        this.id=id;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
}
