package programmer.zaman.now.application;

public class EqualsApp {
    public static void main(String[] args) {

        String first = "Rafiq";
        first = first + " " + "Alhariri";

        System.out.println(first);

        String second = "Rafiq Alhariri";
        System.out.println(second);

        System.out.println(first == second);
        System.out.println(first.equals(second));

        String third = "Rafiq Alhariri";

        System.out.println(second == third);
    }
}
