package util;

public class MathCalculator {
    public static double hesablama(double a,double b,char operation){
        double result  = 0;

        switch(operation){
            case '+':
                result = a+b;
                break;
            case '-':
                result = a-b;
                break;
            case '*' :
                result = a*b;
                break;
            case '/':
                result = a/b;
                break;
        }
        return result;
    }
}
