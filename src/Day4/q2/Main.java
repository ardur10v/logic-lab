package Capgemini.Day4.q2;

public class Main {
    public static void main(String[] args) {
        Rectangle rc = new Rectangle();
        rc.setWidth(15);
        rc.setHeight(20);
        System.out.println(rc.area());
        System.out.println(rc.perimeter());
        rc.setWidth(0);
        System.out.println(rc.getWidth());

    }
}
