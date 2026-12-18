
public class Task3 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Hello beautiful world");

        String unwanted = " beautiful";
        int start = text.indexOf(unwanted);
        int end = start + unwanted.length();

        text.delete(start, end);

        System.out.println(text);
    }
}
