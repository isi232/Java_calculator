package util;

import java.util.Scanner;

public class input_operator {
    public static char operator_yaz(String mesaj){
        System.out.println(mesaj);
        return new Scanner(System.in).nextLine().charAt(0);
    }
}
