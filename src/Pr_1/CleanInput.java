package Pr_1;
import java.util.Scanner;

public class CleanInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(fixString(scanner.nextLine()));
    }

    public static String fixString(String str) {
        if (str.isBlank()){
           return "Вы ничего не ввели";
        }

        return str.trim();

    }
}

