public class Lion extends Animal {
    public Lion(String id) {
        super(id);
        System.out.println("Создан новый лев: " + id);
    }

    @Override
    public String toString() {
        return "Я ем Мясо";
    }
}
