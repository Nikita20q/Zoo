import java.util.List;

public class ExhibitionService {
    private ExhibitionRepository repository;

    public ExhibitionService(ExhibitionRepository repository) {
        this.repository = repository;
    }

    public void createExhibition(Animal animal, String location, String exhibitionId) {
        String animalId = animal.getAnimalId();
        String date = java.time.LocalDate.now().toString();
        ExhibitionInfo info = new ExhibitionInfo(animalId, location, exhibitionId, date);
        repository.save(info);
    }

    public List<ExhibitionInfo> getExhibitionRecords(String animalId) {
        return repository.getForAnimal(animalId);
    }
}