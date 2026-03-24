import java.util.Scanner;

public class ZooMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ZooDog dog = new ZooDog("Buddy", 3, true);
        ZooCat cat = new ZooCat("Kitty", 2, true);
        ZooElephant elephant = new ZooElephant("Dumbo", 10, false);

        int choice;
        do {
            System.out.println("\n--- ZOO MANAGEMENT MENU ---");
            System.out.println("1. Test Inheritance & Super (Show Info)");
            System.out.println("2. Test Overloading (Eat)");
            System.out.println("3. Test Overriding (Make Sound)");
            System.out.println("4. Test Specific Methods");
            System.out.println("5. Test Runtime Polymorphism");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    dog.showInfo();
                    cat.showInfo();
                    elephant.showInfo();
                    break;
                case 2:
                    dog.eat();
                    dog.eat("Bone");
                    break;
                case 3:
                    dog.makeSound();
                    cat.makeSound();
                    elephant.makeSound();
                    break;
                case 4:
                    dog.fetchBall();
                    cat.climbTree();
                    elephant.sprayWater();
                    break;
                case 5:
                    System.out.println("--- Testing Polymorphism with ZooAnimal reference ---");
                    ZooAnimal myAnimal;
                    myAnimal = dog;
                    myAnimal.makeSound();
                    myAnimal = elephant;
                    myAnimal.makeSound();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
        scanner.close();
    }
}