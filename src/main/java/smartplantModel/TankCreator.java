package smartplantModel;

public class TankCreator extends PlantCreator {
    @Override
    public Plant createPlant(String name) {
        return new Tank(name);
    }
}