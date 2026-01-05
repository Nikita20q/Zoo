import java.util.ArrayList;
import java.util.List;

public class Aviary {
    private List<Animal> aviary = new ArrayList<>();
    private String id;
    private int maxCapacity;
    private int countAnimal;

    protected void addAnimal(Animal animal) {
        if (!animal.getIsChecked()) {
            System.out.println("Прежде чем добавить питомца, он должен пройти мед оследование");
        } else if (!animal.getIsHealthy()) {
            System.out.println("Прежде чем добавить питомца: " + animal.getAnimalId() + " в вольер, его необходимо вылечить");
        } else {
            if (countAnimal + 1 <= maxCapacity) {
                System.out.print("В вольер: " + id + " добавлен: " + animal.getAnimalId());
                if (animal.getIsHealthy()) System.out.println(" (Здоров)");
                else System.out.println(" (Болен)");
                aviary.add(animal);
                countAnimal ++;
            } else {
                System.out.println(animal.getAnimalId() + " не был добавлен в вольер - достигнут лимит");
            }
        }
    }

    public Aviary(String id, int maxCapacity) {
        System.out.println("Создан вольер: " + id);
        this.id = id;
        this.maxCapacity = maxCapacity;
        countAnimal = 0;
    }

    public String getId() {
        return id;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public List<Animal> getAviary() {
        return aviary;
    }
}