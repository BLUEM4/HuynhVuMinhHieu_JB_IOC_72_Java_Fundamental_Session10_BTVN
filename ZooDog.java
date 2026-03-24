public class ZooDog extends ZooMammal {
    public ZooDog(String name, int age, boolean hasFur) {
        super(name, age, hasFur);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }

    public void fetchBall() {
        System.out.println(name + " is fetching the ball!");
    }
}