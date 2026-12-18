
public class Task2 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("I love programming");

        int position = text.indexOf("programming");
        text.insert(position, "Java ");

        System.out.println(text);
    }
}
