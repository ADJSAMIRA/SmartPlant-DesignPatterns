package smartplantModel;

public class FullState implements PlantState {
    @Override
    public String getStatusLabel() {
        return " [SATURÉ 100%]";
    }

    @Override
    public boolean canBeWatered() {
        return false; // Bloqui s9iyane ki tkoun 100%
    }

    @Override
    public void handleTimePass(Plant plant) {
        plant.reduceWater(plant.getEvaporationRate());
    }
}