public class ZooAnimal {
    protected String name;
    protected int age;

    public ZooAnimal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void showInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public void makeSound() {
        System.out.println("Some generic animal sound");
    }

    // Overloading eat()
    public void eat() {
        System.out.println(name + " is eating...");
    }

    public void eat(String food) {
        System.out.println(name + " is eating " + food);
    }
}