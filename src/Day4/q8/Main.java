package Capgemini.Day4.q8;

public class Main {
    public static void main(String[] args) {
        Temperature temp1=new Temperature(37);
        System.out.println(temp1.toFahrenheit());
        System.out.println(temp1.getCelsius());
        Temperature temp2=temp1.withCelcius(30.0);
        System.out.println(temp2.getCelsius());
    }
}
