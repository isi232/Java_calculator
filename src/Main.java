import static util.MathCalculator.hesablama;
import static util.input_num.reqem_teleb_et;
import static util.input_operator.operator_yaz;

public class Main{
    public static void main(String[] args){
        double a = reqem_teleb_et("a ni daxile edin:");
        double b = reqem_teleb_et("b ni daxil edin:");
        char operation = operator_yaz("operator daxil edin: ");
        double netice = hesablama(a,b,operation);
        System.out.println("netice: "+netice);
    }
}