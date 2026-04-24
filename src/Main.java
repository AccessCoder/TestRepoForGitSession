public class Main {

    //sichtbarkeit static void {name der Methode} (Übergabeparameter)
    public static void main(String[] args) {
       //Was hier steht wird ausgeführt
        System.out.println("Hello World");


        //Datentypen
        //Primitive Datentypen
        //Ganzzahlen
        byte byte1 = 1; //-128 - 127 8bit
        short short1 = 1; // -32.768 - 32.767 16bit
        /** Default! **/
        int int1 = 1; // - 2.147.483.648 - 2.147.483.647 32bit
        long long1 = 1l; //-9,223,372,036,854,775,808 - 9,223,372,036,854,775,807 64bit

        //Fließkommazahlen
        float float1 = 1.0f; //32bit
        /** Default! **/
        double double1 = 1.0; //64bit

        //Wahrheitswerte
        boolean bool1 = true;
        boolean bool2 = false;

        //Zeichen
        char char1 = '1';
        char char2 = '!';

        //Komplexe Datentypen
        String str1 = "Hello World";

        //Operatoren
        //Mathematischen
        int a = 2;
        int b = 5;
        int sum = a + b;
        int diff = b - a;
        int prod = a * b;
        int quotient = b / a;
        System.out.println("sum = " + sum);
        System.out.println("diff = " + diff);
        System.out.println("prod = " + prod);
        System.out.println("quotient = " + quotient);
        //Vergleichs
        int c = 4;
        int d = 1;
        boolean isEqual = c == d;
        boolean isGreater = (c > d); //true //false
        boolean isLess = c < d;
        boolean isGreaterOrEqual = c >= d;
        boolean isLessOrEqual = c <= d;
        System.out.println("isEqual = " + isEqual);
        System.out.println("isGreater = " + isGreater);
        System.out.println("isLess = " + isLess);
        System.out.println("isGreaterOrEqual = " + isGreaterOrEqual);
        System.out.println("isLessOrEqual = " + isLessOrEqual);

        //Logische
        /**
         * UND Operator && Beispiel: a>b && a>c && a>d && a>z
         * ODER Operator || Beispiel: a>b || a>c
         * NICHT Operator ! Beispiel: !(a>b)
         * isLongEnough && containsDigit && containsLC && containsUC && !isForbidden
         * true         &&  true         && true       && true       && true
         * **/


        String str2 = new String("Hello World");
        String str3 = new String("Hello World");

        System.out.println("Check123 " + (str2.equals(str3)));

        int age = 25;
        String name = "Max";

        String x = "hello ".concat("world");
        String y = "Hello, my Name is " + name + " and I am " + age + " years old";
        String z = String.format("Hello, my Name is %S and I am %o years old!", name, age);
        System.out.println(y);
        System.out.println(z);
        System.out.printf("Hello, my Name is %s and I am %s years old!", name, age);

    }//<-- Bis hier!

    //Hier nicht mehr!

    // sichtbarkeit static Rückgabewert
    public static int sum(int currywurst, int pommes) {
        return currywurst+pommes;
    }
}
