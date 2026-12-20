package smartplant;

import smartplantModel.PlantManager;
import smartplantController.PlantController;
import smartplantView.PlantView;
import javax.swing.UIManager; // L'astuce ta3 l'interface

public class
Main {
    public static void main(String[] args) {

        // Hdi hya l'astuce bch tredi l'interface moderne (Graphics mliha)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // L'architecture MVC s'hiha
        PlantManager model = new PlantManager();
        PlantView view = new PlantView();

        new PlantController(view, model);
    }
}