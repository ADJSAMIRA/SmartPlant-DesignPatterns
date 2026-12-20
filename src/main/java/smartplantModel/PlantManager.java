package smartplantModel;

import java.util.ArrayList;
import java.util.List;

public class PlantManager {
    private List<Plant> plants = new ArrayList<>();

    public void addPlant(Plant p) {
        plants.add(p);
    }

    public List<Plant> getPlants() {
        return plants;
    }
}