package capgeminiAssessment28Feb;

//Question 2 - Exception Handling question

//Description
//Create a subclass of class HashMap<String,String> which stores username and password.
//For this override the method put(key, value).
//It throws an exception UsernameExistsException if some username is entered again.

import java.util.HashMap;
import java.util.Scanner;

class Base {
    HashMap<String, String> hs;
    Base () {
        hs = new HashMap<>();
    }
    void put(String key, String value) {
        System.out.println("Base class method called");
    }
}

class Child extends Base {
    @Override
    void put(String key, String value) {
        System.out.println("Derived class method called");
        try {
            if (!hs.containsKey(key)) {
                hs.put(key, value);
                System.out.println("User added successfully");
            } else {
                throw new Exception();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class ExceptionHandling {
    static void main() {
        Base obj = new Child();
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine();
        String key, value;

        while(n > 0) {
            key = scanner.nextLine();
            value = scanner.nextLine();

            obj.put(key, value);

            n--;
        }
    }
}
