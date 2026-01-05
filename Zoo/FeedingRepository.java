import java.util.LinkedList;
import java.util.List;

public interface FeedingRepository {
    void save(FeedingInfo info);
    List<FeedingInfo> getForAnimal(String animalId);
}
