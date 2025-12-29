package Capgemini.Day4.q4;

public class MathUtil {
    private MathUtil(){

    }

    public static int max(int a,int b){
        return (a>b)?a:b;
    }

    public static int clamp(int v,int min,int max){
        if (v < min) return min;
        if (v > max) return max;
        return v;
    }
}
