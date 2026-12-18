
public class Task4 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("I like Pythin");

        int wrongIndex = text.indexOf("Pythin") + 4;
        text.setCharAt(wrongIndex, 'o');

        System.out.println(text);
    }
}
