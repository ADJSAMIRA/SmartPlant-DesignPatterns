package smartplantModel;

public abstract class Plant {
    private String name;
    private String type;
    private int waterLevel;
    private int evaporationRate;
    private PlantState currentState;

    public Plant(String name, String type, int waterLevel, int evaporationRate) {
        this.name = name;
        this.type = type;
        this.evaporationRate = evaporationRate;
        setWaterLevel(waterLevel);
    }

    public void setWaterLevel(int waterLevel) {
        this.waterLevel = Math.max(0, Math.min(100, waterLevel));

        if (this.waterLevel >= 100) {
            this.currentState = new FullState();
        } else if (this.waterLevel <= 30) {
            this.currentState = new ThirstyState();
        } else {
            this.currentState = new NormalState();
        }
    }

    public boolean canBeWatered() {
        return currentState.canBeWatered();
    }

    public String getStatusLabel() {
        return currentState.getStatusLabel();
    }

    public void passTime() {
        currentState.handleTimePass(this);
    }

    public void addWater(int amount) {
        setWaterLevel(this.waterLevel + amount);
    }

    public void reduceWater(int amount) {
        setWaterLevel(this.waterLevel - amount);
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getWaterLevel() {
        return waterLevel;
    }

    public int getEvaporationRate() {
        return evaporationRate;
    }
}