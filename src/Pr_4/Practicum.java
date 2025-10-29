package Pr_4;

public class Practicum {
    public static void main(String[] args) {
        Capitalizator check = new Capitalizator();
        System.out.println(check.capitalize("я не волшебник, я только учусь!"));
    }

    public static class Capitalizator {
        public String capitalize(String str) {
            str=str.substring(0,1).toUpperCase()+str.substring(1);
            return str;
        }
    }



}

