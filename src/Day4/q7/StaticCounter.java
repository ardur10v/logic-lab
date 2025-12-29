package Capgemini.Day4.q7;

public class StaticCounter {
    private int value;
    public static int instances=0;
    public StaticCounter(){
        instances++;
    }
    public void decrement(){
        value--;
    }
    public void increment(){
        value++;
    }
    public int getValue(){
        return value;
    }    
}
