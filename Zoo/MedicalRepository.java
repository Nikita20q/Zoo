import java.util.List;

public interface MedicalRepository {
    void save(MedicalInfo medicalInfo);
    List<MedicalInfo> getForAnimal(String animalId);
}
