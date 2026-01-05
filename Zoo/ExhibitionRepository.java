import java.util.List;

public interface ExhibitionRepository {
    void save(ExhibitionInfo exhibitionInfo);
    List<ExhibitionInfo> getForAnimal(String animalId);
}