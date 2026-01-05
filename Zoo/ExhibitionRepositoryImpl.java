import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class ExhibitionRepositoryImpl implements ExhibitionRepository {
    private final Map<String, List<ExhibitionInfo>> records = new HashMap<>();

    @Override
    public void save(ExhibitionInfo record) {
        String id = record.getAnimalId();
        List<ExhibitionInfo> list = records.get(id);

        if (list == null) {
            list = new LinkedList<>();
            records.put(id, list);
        }

        list.add(record);
    }

    @Override
    public List<ExhibitionInfo> getForAnimal(String animalId) {
        List<ExhibitionInfo> result = records.get(animalId);
        return result != null ? result : new LinkedList<>();
    }
}
