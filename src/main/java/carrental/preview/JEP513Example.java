package carrental.preview;

// Demonstrates flexible constructor bodies (JEP 513)
class Person {
    int age;

    Person(int age) {
        // Person constructor prints age and calls show()
        this.age = age;
        show();
    }

    void show() {
        System.out.println("Age: " + this.age);
    }
}

public class JEP513Example {
    String officeID;

    // Demonstrate that we can initialize fields and validate before super()
    JEP513Example(int age, String officeID) {
        if (age < 0)
            throw new IllegalArgumentException("Negative age");
        this.officeID = officeID; // initialize before calling super
        // Now call a superclass-like constructor by creating a Person and delegating
        // For the sample we simply create a Person instance to show ordering.
        new Person(age);
        System.out.println("Office: " + this.officeID);
    }

    public static void main(String[] args) {
        // Demonstrate constructor behavior
        new JEP513Example(42, "CAM-FORA");
    }
}
