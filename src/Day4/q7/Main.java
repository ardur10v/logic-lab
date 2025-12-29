package Capgemini.Day4.q7;

public class Main {
    public static void main(String[] args) {
        StaticCounter a=new StaticCounter();
        StaticCounter b=new StaticCounter();
        StaticCounter c=new StaticCounter();
        a.decrement();
        a.decrement();
        c.increment();
        b.increment();
        System.out.println(a.getValue());
        System.out.println(b.getValue());
        System.out.println(c.getValue());
        System.out.println(StaticCounter.instances);
    }
}
