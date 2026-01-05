import java.util.List;

public class VeterinarService {
    MedicalRepository medicalRepository;
    public VeterinarService(MedicalRepository medicalRepository) {
        this.medicalRepository = medicalRepository;
    }

    public void heal(Animal animal, Veterinar veterinar) {
        System.out.println("Ветеринар: " + veterinar.getId() + " вылечил: " + animal.getAnimalId());
        animal.setHealthy(true);
        MedicalInfo info = new MedicalInfo(animal.getAnimalId(), "Heal",veterinar.getId(), "Date", true);
        medicalRepository.save(info);
    }

    public void medCheck(Animal animal, Veterinar veterinar) {
        String result = (animal.getIsHealthyForCheck() == true) ? "здоров" : "болен";
        System.out.println("Ветеринар: " + veterinar.getId() + " обследовал: " + animal.getAnimalId() + ", питомец оказаля: " + result);
        animal.setChecked(true);
        boolean actualHealth = animal.getIsHealthyForCheck();
        MedicalInfo info = new MedicalInfo(animal.getAnimalId(), "Check", veterinar.getId(), "Date", actualHealth);
        medicalRepository.save(info);
    }

    public void printReport(String animalId) {
        System.out.println(getMedicalRecords(animalId));
    }

    public List<MedicalInfo> getMedicalRecords(String animalId) {
        return medicalRepository.getForAnimal(animalId);
    }
}
