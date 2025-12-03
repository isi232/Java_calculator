package util;

import java.util.Scanner;

public class input_num {
    public static double reqem_teleb_et(String mesaj){
        System.out.println(mesaj);
        return new Scanner(System.in).nextDouble();
    }
}
