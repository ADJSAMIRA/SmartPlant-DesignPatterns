package smartplantModel;

public interface PlantState {
    String getStatusLabel();
    boolean canBeWatered();
    void handleTimePass(Plant plant);
}