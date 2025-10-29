package Pr_2;

import java.util.Scanner;

public class TextEditor {


    public static void main(String[] args) {
        print("Привет");
        capsLock();
        print("Привет");
        capsLock();
        print("Привет");
        capsLock();

    }

    private static boolean isCapsLock = false;


    public static void capsLock() {
        // Здесь нужно изменить значение флага isCapsLock на противоположное
        isCapsLock = !isCapsLock;
    }

    public static void print(String str) {
        // а здесь нужно распечатать строку или в верхнем регистре, или без изменений, учитывая флаг
        if(isCapsLock){
            System.out.println(str.toUpperCase());
        }
        else{
            System.out.println(str);

        }
    }
}


