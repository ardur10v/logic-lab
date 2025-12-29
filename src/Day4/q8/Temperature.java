package Capgemini.Day4.q8;

public class Temperature {
    private final double celsius;
    public Temperature(double celcius){
        this.celsius=celcius;
    }
    public double toFahrenheit(){
        return (celsius*9/5)+32;
    }
    public Temperature withCelcius(double c){
        return new Temperature(c);
    }
    public double getCelsius(){
        return celsius;
    }
}
