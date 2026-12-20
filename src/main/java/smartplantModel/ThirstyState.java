package smartplantModel;

public class ThirstyState implements PlantState {
    @Override
    public String getStatusLabel() {
        return " [ALERTE : SOIF !]";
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