import java.util.Random;

public abstract class Animal {
    private boolean isHealthy;
    private boolean isChecked;
    private String animalId;
    private boolean isFeed;

    Animal(String animalId) {
        Random random = new Random();
        int isHealthyChance = random.nextInt(100);
        this.isHealthy = isHealthyChance < 90;
        this.animalId = animalId;
    }

    public String getAnimalId() {
        return animalId;
    }

    public boolean getIsHealthy() {
        if (!isChecked) {
            System.out.println("Пока питомец не обследован, нельзя точно сказать, что он здоров. Пройдите обследование.");
            return false;
        }
        return isHealthy;
    }
    protected boolean getIsHealthyForCheck() { return isHealthy; }
    protected void setHealthy(boolean healthy) {
        this.isHealthy = healthy;
    }

    protected void setFeed(boolean isFeed) {
        this.isFeed = isFeed;
    }

    protected void setChecked(boolean checked) { this.isChecked = checked; }
    public boolean getIsChecked() {
        return isChecked;
    }
}
