package smartplantModel;

public class NormalState implements PlantState {
    @Override
    public String getStatusLabel() {
        return "";
    }

    @Override
    public boolean canBeWatered() {
        return true;
    }

    @Override
    public void handleTimePass(Plant plant) {
        plant.reduceWater(plant.getEvaporationRate());
    }
}