import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class MedicalRepositoryImpl implements MedicalRepository {

    private final Map<String, List<MedicalInfo>> records = new HashMap<>();

    @Override
    public void save(MedicalInfo record) {
        String id = record.getAnimalId();
        List<MedicalInfo> list = records.get(id);

        if (list == null) {
            list = new LinkedList<>();
            records.put(id, list);
        }

        list.add(record);
    }


    @Override
    public List<MedicalInfo> getForAnimal(String animalId) {
        List<MedicalInfo> result = records.get(animalId);
        return result != null ? result : new LinkedList<>();
    }
}
