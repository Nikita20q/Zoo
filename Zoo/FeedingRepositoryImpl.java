import java.util.*;

public class FeedingRepositoryImpl implements FeedingRepository{
    private final Map<String, List<FeedingInfo>> records = new HashMap<>();

    @Override
    public void save(FeedingInfo record) {
        String id = record.getAnimalId();
        List<FeedingInfo> list = records.get(id);

        if (list == null) {
            list = new LinkedList<>();
            records.put(id, list);
        }

        list.add(record);
    }

    @Override
    public List<FeedingInfo> getForAnimal(String animalId) {
        List<FeedingInfo> result = records.get(animalId);
        return result != null ? result : new LinkedList<>();
    }
}