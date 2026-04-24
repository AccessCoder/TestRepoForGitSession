import org.w3c.dom.ls.LSOutput;

public class Conditions {

    static void main() {

        int a = 51;

        if (a == 1) {
            System.out.println("Montag");
        } else if (a == 2) {
            System.out.println("Dienstag");
        } else if (a == 3) {
            System.out.println("Mittwoch");
        } else if (a == 4) {
            System.out.println("Donnerstag");
        } else if (a == 5) {
            System.out.println("Freitag");
        } else {
            System.out.println("Wochenende");
        }

        //Switch für byte, short, int, String & enum
        //Jump Table
        switch (a) {
            case 1 -> System.out.println("Montag");
            case 2 -> System.out.println("Dienstag");
            case 3 -> System.out.println("Mittwoch");
            case 4 -> System.out.println("Donnerstag");
            case 5 -> System.out.println("Freitag");
            default -> System.out.println("Wochenende");
        }

        //Condition ? true : false
        String x = (a >= 50) ? "Hat bestanden" : "Hat nicht bestanden";

        System.out.println(x);

    }
}
