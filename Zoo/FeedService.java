import java.util.List;

public class FeedService {
    FeedingRepository repository;

    public FeedService(FeedingRepository repository) {
        this.repository = repository;
    }

    public void autoFeed(Animal animal, String feed, Keeper keeper) {
        animal.setFeed(true);
        String aId = animal.getAnimalId();
        String eId = keeper.getId();
        FeedingInfo info = new FeedingInfo(aId, feed, eId);
        repository.save(info);
    }

    public List<FeedingInfo> getFeedingRecords(String animalId) {
        return repository.getForAnimal(animalId);
    }
}
