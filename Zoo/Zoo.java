import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private List<Aviary> aviaries = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();

    private VeterinarService veterinaryService;
    private FeedService feedService;
    private ExhibitionService exhibitionService;

    public Zoo(VeterinarService veterinaryService, FeedService feedService, ExhibitionService exhibitionService) {
        System.out.println("Зоопарк создан");
        this.veterinaryService = veterinaryService;
        this.feedService = feedService;
        this.exhibitionService = exhibitionService;
    }

    public void addAnimalToExhibition(Animal animal, String location, String exhibitionId) {
        if (!animal.getIsHealthy()) {
            System.out.println("Животное " + animal.getAnimalId() + " больно — не может участвовать в выставке");
            return;
        }
        exhibitionService.createExhibition(animal, location, exhibitionId);
        System.out.println("Животное " + animal.getAnimalId() + " добавлено на выставку " + exhibitionId);
    }

    private Veterinar findAvailableVeterinarian() {
        for (Employee emp : employees) {
            if (emp instanceof Veterinar) {
                return (Veterinar) emp;
            }
        }
        throw new IllegalStateException("Нет доступного ветеринара!");
    }

    private Keeper findAvailableKeeper() {
        for (Employee emp : employees) {
            if (emp instanceof Keeper) {
                return (Keeper) emp;
            }
        }
        throw new IllegalStateException("Нет доступного кипера!");
    }

    public void admitAnimal(Animal animal) {
        Veterinar vet = findAvailableVeterinarian();

        veterinaryService.medCheck(animal, vet);
        if (!animal.getIsHealthy())
            veterinaryService.heal(animal, vet);
    }

    public void feedAnimal(Animal animal, String feedType) {
        Keeper kep = findAvailableKeeper();
        feedService.autoFeed(animal, feedType, kep);
        System.out.println(
                "Питомец: " + animal.getAnimalId() + "накормлен едой: " + feedType + "покормил: " + kep.getName());
    }

    private void createExhibition() {

    }

    public void addAviary(Aviary aviary) {
        System.out.println("Добавлен новый вольер: " + aviary.getId());
        aviaries.add(aviary);
    }

    public void addAnimal(Aviary aviary, Animal animal) {
        admitAnimal(animal);
        aviary.addAnimal(animal);
    }

    public List<Aviary> getAviaries() {
        return aviaries;
    }

    public void addEmployees(Employee employee) {
        System.out.println("Добавлен новый сотрудник: " + employee.getId());
        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void printReport(String animalId) {
        veterinaryService.printReport(animalId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Отчёт зоопарка ===\n");

        List<Animal> allAnimals = new ArrayList<>();
        for (Aviary aviary : aviaries) {
            allAnimals.addAll(aviary.getAviary());
        }

        sb.append("Общее количество:\n");
        sb.append("  Животных: ").append(allAnimals.size()).append("\n");
        sb.append("  Сотрудников: ").append(employees.size()).append("\n");
        sb.append("\n");

        if (employees.isEmpty()) {
            sb.append("Сотрудников нет.\n");
        } else {
            sb.append("Сотрудники:\n");
            for (Employee emp : employees) {
                String role = emp instanceof Veterinar ? "Ветеринар"
                        : emp instanceof Keeper ? "Смотритель" : "Сотрудник";
                sb.append("  — [").append(emp.getId()).append("] ")
                        .append(emp.getName()).append(" (").append(role).append(")\n");
            }
        }
        sb.append("\n");

        if (allAnimals.isEmpty()) {
            sb.append("Нет животных в зоопарке.\n");
        } else {
            sb.append("Животные:\n");
            for (Animal animal : allAnimals) {
                String animalId = animal.getAnimalId();
                String species = animal instanceof Lion ? "Лев" : animal instanceof Penguin ? "Пингвин" : "Животное";
                String healthStatus = animal.getIsHealthy() ? "здоров" : "болен";

                sb.append("  [").append(animalId).append("] ")
                        .append(species).append(" — статус: ").append(healthStatus).append("\n");

                List<MedicalInfo> medicalRecords = veterinaryService.getMedicalRecords(animalId);
                sb.append("    Медицинские осмотры: ").append(medicalRecords.size()).append("\n");

                List<FeedingInfo> feedingRecords = feedService.getFeedingRecords(animalId);
                sb.append("    Кормлений: ").append(feedingRecords.size()).append("\n");

                List<ExhibitionInfo> exhibitionRecords = exhibitionService.getExhibitionRecords(animalId);
                sb.append("    Выставок: ").append(exhibitionRecords.size()).append("\n");

                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
