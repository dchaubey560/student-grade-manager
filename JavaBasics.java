import java.util.Scanner;
 
public class JavaBasics{
 
    // ── 7. Method ────────────────────────────────────────────────────────────
    static int add(int a, int b) {
        return a + b;
    }
 
    // ── 8. Class & Object ────────────────────────────────────────────────────
    static class Dog {
        String name;
        int age;
 
        void bark() {
            System.out.println(name + " says: Woof!");
        }
    }
 
    // ── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        // ── 1. Hello World ───────────────────────────────────────────────────
        System.out.println("=== 1. Hello World ===");
        System.out.println("Hello, World!");
 
        // ── 2. Variables & Data Types ────────────────────────────────────────
        System.out.println("\n=== 2. Variables & Data Types ===");
        int age = 20;
        double price = 99.99;
        char grade = 'A';
        boolean isStudent = true;
        String name = "Alice";
        System.out.println(name + " is " + age + " years old.");
        System.out.println("Price: " + price + ", Grade: " + grade + ", Student: " + isStudent);
 
        // ── 3. If-Else ───────────────────────────────────────────────────────
        System.out.println("\n=== 3. If-Else Statement ===");
        int marks = 75;
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }
 
        // ── 4. For Loop ──────────────────────────────────────────────────────
        System.out.println("\n=== 4. For Loop ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }
 
        // ── 5. While Loop ────────────────────────────────────────────────────
        System.out.println("\n=== 5. While Loop ===");
        int i = 1;
        while (i <= 5) {
            System.out.println("Number: " + i);
            i++;
        }
 
        // ── 6. Array ─────────────────────────────────────────────────────────
        System.out.println("\n=== 6. Array ===");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) {
            System.out.println(num);
        }
 
        // ── 7. Method ────────────────────────────────────────────────────────
        System.out.println("\n=== 7. Method ===");
        int result = add(5, 3);
        System.out.println("Sum of 5 + 3 = " + result);
 
        // ── 8. Class & Object ────────────────────────────────────────────────
        System.out.println("\n=== 8. Class & Object ===");
        Dog dog = new Dog();
        dog.name = "Bruno";
        dog.age = 3;
        dog.bark();
        System.out.println(dog.name + " is " + dog.age + " years old.");
 
        // ── 9. User Input ────────────────────────────────────────────────────
        System.out.println("\n=== 9. User Input ===");
        System.out.print("Enter your name: ");
        String userName = sc.nextLine();
        System.out.print("Enter your age: ");
        int userAge = sc.nextInt();
        System.out.println("Hello " + userName + ", you are " + userAge + " years old.");
 
        // ── 10. Calculator ───────────────────────────────────────────────────
        System.out.println("\n=== 10. Simple Calculator ===");
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.println("Add:      " + (a + b));
        System.out.println("Subtract: " + (a - b));
        System.out.println("Multiply: " + (a * b));
        System.out.println("Divide:   " + (b != 0 ? a / b : "undefined"));
 
        sc.close();
        System.out.println("\nDone!");
    }
}