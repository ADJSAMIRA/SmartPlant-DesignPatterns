package smartplantModel;

public class FleurCreator extends PlantCreator {
    @Override
    public Plant createPlant(String name) {
        return new Fleur(name);
    }
}