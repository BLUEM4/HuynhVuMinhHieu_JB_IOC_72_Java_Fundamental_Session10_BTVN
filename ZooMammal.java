public class ZooMammal extends ZooAnimal {
    private boolean hasFur;

    public ZooMammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Has fur: " + (hasFur ? "Yes" : "No"));
    }
}