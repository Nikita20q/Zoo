public class ExhibitionInfo {
    private String animalId;
    private String location;
    private String exhibitionId;
    private String date;

    public String getAnimalId() {
        return animalId;
    }

    ExhibitionInfo(String animalId, String location, String exhibitionId, String date) {
        this.animalId = animalId;
        this.location = location;
        this.exhibitionId = exhibitionId;
        this.date = date;
    }
    public String getExhibitionId() {
        return exhibitionId;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Выставка ID: " + exhibitionId + ", место: " + location + ", дата: " + date;
    }
}
