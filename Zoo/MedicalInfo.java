import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class MedicalInfo {
    private String animalId;
    private String type;
    private String veterinarianId;
    private LocalDateTime date;
    private boolean isHealthy;

    public MedicalInfo(String animalId, String type, String veterinarianId, String date, boolean isHealthy) {
        this.animalId = animalId;
        this.veterinarianId = veterinarianId;
        this.date = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
        this.isHealthy = isHealthy;
        this.type = type;
    }

    public String getAnimalId() { return animalId; }
    public String getType() { return type; }
    public String getVeterinarianId() { return veterinarianId; }
    public LocalDateTime getDate() { return date; }
    public boolean isHealthy() { return isHealthy; }

    @Override
    public String toString() {
        return "Животное id: " + animalId + " тип записи: " + type + " id ветеринара: " + veterinarianId + " дата: " + date + " здоров: " + isHealthy;
    }
}
