public class Main {
    public static void main(String[] args) {
        MedicalRepository medicalRepository = new MedicalRepositoryImpl();
        FeedingRepository feedingRepository = new FeedingRepositoryImpl();
        ExhibitionRepository exhibitionRepository = new ExhibitionRepositoryImpl();

        VeterinarService veterinarService = new VeterinarService(medicalRepository);
        FeedService feedService = new FeedService(feedingRepository);
        ExhibitionService exhibitionService = new ExhibitionService(exhibitionRepository);

        Zoo zoo = new Zoo(veterinarService, feedService, exhibitionService);

        Veterinar veterinar = new Veterinar("1", "Олег");
        Veterinar veterinar1 = new Veterinar("2", "Вася");
        zoo.addEmployees(veterinar);
        zoo.addEmployees(veterinar1);

        Keeper keeper = new Keeper("3", "Антон");
        Keeper keeper1 = new Keeper("4", "Петя");
        zoo.addEmployees(keeper);
        zoo.addEmployees(keeper1);

        Aviary lionAviary = new Aviary("Lion aviary", 3);
        zoo.addAviary(lionAviary);

        Aviary penguinAviary = new Aviary("Penguin aviary", 4);
        zoo.addAviary(penguinAviary);

        Animal lion1 = new Lion("Lion 1");
        Animal lion2 = new Lion("Lion 2");
        Animal lion3 = new Lion("Lion 3");
        Animal lion4 = new Lion("Lion 4");
        zoo.addAnimal(lionAviary, lion1);
        zoo.addAnimal(lionAviary, lion2);
        zoo.addAnimal(lionAviary, lion3);
        zoo.addAnimal(lionAviary, lion4);

        Animal penguin1 = new Penguin("Penguin 1");
        Animal penguin2 = new Penguin("Penguin 2");
        zoo.addAnimal(penguinAviary, penguin1);
        zoo.addAnimal(penguinAviary, penguin2);

        zoo.feedAnimal(penguin2, "fish");
        zoo.feedAnimal(penguin1, "fish");
        zoo.feedAnimal(penguin1, "fish");
        zoo.feedAnimal(lion2, "meat");

        String exhibitionId = "exh-01";
        zoo.addAnimalToExhibition(lion1, "Главный павильон", exhibitionId);
        zoo.addAnimalToExhibition(lion2, "Главный павильон", exhibitionId);
        zoo.addAnimalToExhibition(penguin1, "Главный павильон", exhibitionId);

        System.out.println(zoo);
    }
}
