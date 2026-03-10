public class ShiftCharacters {
    public static String convert(String str) {
        if(str.length() < 3)
            return str;

        return str.substring(2) + str.substring(0, 2);
    }
    static void main() {
        String str = "program";

        System.out.println("Result : " + convert(str));
    }
}
