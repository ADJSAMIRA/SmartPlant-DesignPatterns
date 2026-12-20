package smartplantModel;

public class CactusCreator extends PlantCreator {
    @Override
    public Plant createPlant(String name) {
        return new Cactus(name);
    }
}