import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class FeedingInfo {
    private final String animalId;
    private final String feedType;
    private final String employeeId;
    private final LocalDateTime date;

    FeedingInfo(String animalId, String feedType, String employeeId) {
        this.animalId = animalId;
        this.feedType = feedType;
        this.employeeId = employeeId;
        this.date = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    }

    public String getAnimalId() {
        return animalId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getFeedType() {
        return feedType;
    }

    @Override
    public String toString() {
        return "еда: " + feedType + ", сотрудник: " + employeeId + ", дата: " + date;
    }
}
