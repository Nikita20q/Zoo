public class Penguin extends Animal {
    public Penguin(String id) {
        super(id);
        System.out.println("Создан пингвин");
    }

    @Override
    public String toString() {
        return "Я ем рыбу";
    }
}
