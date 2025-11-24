package carrental.preview;

import java.time.LocalDate;

public class JEP512Example {
    // Instance main (non-static) demonstrates JEP 512 instance main methods.
    void main() {
        // Using IO from java.lang (JEP 512) if available; fall back to System if not.
        String name;
        try {
            name = java.lang.IO.readln("Enter your name: ");
        } catch (NoClassDefFoundError | Exception e) {
            System.out.print("Enter your name: ");
            try (java.util.Scanner s = new java.util.Scanner(System.in)) {
                name = s.nextLine();
            }
        }

        try {
            java.lang.IO.println("Hello, " + name + "! Today is " + LocalDate.now());
        } catch (NoClassDefFoundError e) {
            System.out.println("Hello, " + name + "! Today is " + LocalDate.now());
        }
    }
}
