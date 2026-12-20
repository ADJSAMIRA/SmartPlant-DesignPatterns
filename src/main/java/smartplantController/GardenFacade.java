package smartplantController;

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import smartplantModel.Plant;
import smartplantModel.PlantManager;

import javax.swing.SwingUtilities;
import java.util.function.Consumer;

public class GardenFacade {
    private PlantManager model;
    private MqttClient mqttClient;

    public GardenFacade(PlantManager model) {
        this.model = model;
    }

    public void initHardwareConnection(Consumer<Integer> onMoistureUpdate) {
        try {
            mqttClient = new MqttClient("tcp://broker.hivemq.com:1883", MqttClient.generateClientId());
            mqttClient.connect();
            mqttClient.setCallback(new MqttCallback() {
                @Override
                public void connectionLost(Throwable cause) {
                    System.out.println("Connexion MQTT perdue.");
                }

                @Override
                public void deliveryComplete(IMqttDeliveryToken token) {
                }

                @Override
                public void messageArrived(String topic, MqttMessage message) {
                    if (topic.equals("smartplant/moisture")) {
                        try {
                            int val = Integer.parseInt(new String(message.getPayload()).trim());
                            SwingUtilities.invokeLater(() -> onMoistureUpdate.accept(val));
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
            });
            mqttClient.subscribe("smartplant/moisture");
        } catch (MqttException e) {
            e.printStackTrace();
        }
    }

    public String waterPlant(String plantName) {
        Plant tank = getPlantByType("Tank");
        Plant target = getPlantByName(plantName);

        if (tank == null || target == null) {
            return "Erreur : Plante ou réservoir introuvable.";
        }
        if (tank.getWaterLevel() < 25) {
            return "Le réservoir est vide ! Remplissez-le d'abord.";
        }
        if (!target.canBeWatered()) {
            return target.getName() + " est déjà saturée (100%) ! Arrosage bloqué par son état.";
        }

        // 1. Consommation depuis le réservoir
        tank.reduceWater(25);

        // 2. Envoi de la commande au matériel IoT (Wokwi)
        if (mqttClient != null && mqttClient.isConnected()) {
            try {
                mqttClient.publish("smartplant/action", new MqttMessage("WATER_ON".getBytes()));
            } catch (MqttException e) {
                e.printStackTrace();
            }
        }

        // 3. Mise à jour du niveau d'eau selon le type
        if (target.getType().equalsIgnoreCase("Fleur")) {
            return "Pompe activée pour " + target.getName() + " !\nTournez le potentiomètre dans Wokwi.";
        } else {
            target.addWater(25);
            return null;
        }
    }

    public void refillTank() {
        Plant tank = getPlantByType("Tank");
        if (tank != null) {
            tank.setWaterLevel(100);
        }
    }

    public void simulateTimePassing() {
        for (Plant p : model.getPlants()) {
            p.passTime();
        }
    }

    private Plant getPlantByType(String type) {
        for (Plant p : model.getPlants()) {
            if (p.getType().equalsIgnoreCase(type)) {
                return p;
            }
        }
        return null;
    }

    private Plant getPlantByName(String name) {
        for (Plant p : model.getPlants()) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
}