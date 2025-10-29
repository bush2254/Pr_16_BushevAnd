package Pr_3;

public class Practicum {
    public static void main(String[] args) {
        FindRepeats check = new FindRepeats();
        int count = check.numberOfRepeats("раз, раз, раз", "раз");
        System.out.println(count);
    }

    static class FindRepeats {
        int numberOfRepeats(String text, String substring) {
            int count =0;
            while (text.contains(substring)){
                count++;
                text=text.substring(text.indexOf(substring)+substring.length());
            }
            return count;
        }
    }

}

