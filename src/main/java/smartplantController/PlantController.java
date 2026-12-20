package smartplantController;

import smartplantModel.CactusCreator;
import smartplantModel.FleurCreator;
import smartplantModel.Plant;
import smartplantModel.PlantCreator;
import smartplantModel.PlantManager;
import smartplantModel.TankCreator;
import smartplantView.PlantView;

import java.util.ArrayList;
import java.util.List;

public class PlantController {
    private PlantView view;
    private PlantManager model;
    private GardenFacade facade;

    public PlantController(PlantView view, PlantManager model) {
        this.view = view;
        this.model = model;
        this.facade = new GardenFacade(model);

        if (model.getPlants().isEmpty()) {
            PlantCreator cactusCreator = new CactusCreator();
            PlantCreator fleurCreator = new FleurCreator();
            PlantCreator tankCreator = new TankCreator();

            model.addPlant(cactusCreator.createPlant("Cactus du Salon"));
            model.addPlant(fleurCreator.createPlant("Fleur Wokwi"));
            model.addPlant(tankCreator.createPlant("Réservoir d'eau"));
        }

        updateView();

        this.view.addWaterListener(e -> {
            String selected = view.getSelectedPlantName();
            if (selected != null) {
                String message = facade.waterPlant(selected);
                if (message != null) {
                    view.appendMessage(message);
                }
                updateView();
            }
        });

        this.view.addRefillListener(e -> {
            facade.refillTank();
            updateView();
        });

        this.view.addPassTimeListener(e -> {
            facade.simulateTimePassing();
            updateView();
        });

        facade.initHardwareConnection(moisture -> {
            for (Plant p : model.getPlants()) {
                if (p.getType().equalsIgnoreCase("Fleur")) {
                    p.setWaterLevel(moisture);
                }
            }
            updateView();
        });
    }

    private void updateView() {
        StringBuilder sb = new StringBuilder("=== État du Jardin ===\n\n");
        List<String> names = new ArrayList<>();

        for (Plant p : model.getPlants()) {
            sb.append("- ").append(p.getName())
                    .append(" [").append(p.getType()).append("] : Eau à ")
                    .append(p.getWaterLevel()).append("%")
                    .append(p.getStatusLabel()).append("\n");

            if (!p.getType().equalsIgnoreCase("Tank")) {
                names.add(p.getName());
            }
        }

        view.updateDisplay(sb.toString());
        view.updatePlantCombo(names);
    }
}