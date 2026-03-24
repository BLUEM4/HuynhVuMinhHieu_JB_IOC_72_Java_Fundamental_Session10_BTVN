public class Main4Ex {
    public static void main(String[] args) {
        // --- TEST BÀI 1 ---
        System.out.println("--- Bài 1: Animal ---");
        Dog d = new Dog("Buddy");
        System.out.print(d.name + ": ");
        d.makeSound();

        // --- TEST BÀI 2 ---
        System.out.println("\n--- Bài 2: Shape ---");
        Shape s1 = new Rectangle(2, 3);
        Shape s2 = new Circle(1);
        System.out.println("Rectangle Area: " + s1.area());
        System.out.println("Circle Area: " + s2.area());

        // --- TEST BÀI 3 ---
        System.out.println("\n--- Bài 3: Computer ---");
        Computer comp = new Computer();
        System.out.println("Price: " + comp.calculatePrice(1000, 100, 50));

        // --- TEST BÀI 4 ---
        System.out.println("\n--- Bài 4: Car ---");
        Car myCar = new Car();
        myCar.accelerate();
        myCar.accelerate(20);
        myCar.accelerate(20, 1);
        myCar.printStatus();
    }
}