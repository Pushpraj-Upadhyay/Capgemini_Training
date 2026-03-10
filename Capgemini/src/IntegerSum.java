import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class IntegerSum {
    static void main() {
        Scanner sc = new Scanner(System.in);

        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int d = sc.nextInt();
            int e = sc.nextInt();

            int sum = a + b + c + d + e;
            System.out.println(sum);
        } catch (InputMismatchException e) {
            System.out.println("Entered value other than integers");
        } catch (NoSuchElementException e) {
            System.out.println("You entered less numbers than 5");
        } catch (IllegalStateException e) {
            System.out.println("User input has prohibited");
        }
        finally {
            sc.close();
        }
    }
}
