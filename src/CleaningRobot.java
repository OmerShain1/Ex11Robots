public class CleaningRobot extends Robot
{
    private int batteryPercentage = 100;
    private int areasCleaned = 0;
    private int energyPerArea;

    public CleaningRobot(String name, int energyPerArea) {
        super(name);
        this.energyPerArea = energyPerArea;
    }

    @Override
    public void work(int amount) {
        if(amount*energyPerArea >= batteryPercentage){
            System.out.println("Not enough battery!");
            return;
        }
        if(!isActive()){
            System.out.println(getName() + " Is OFF");
            return;
        }
        if(amount<=0){
            System.out.println("Invalid amount");
            return;
        }

        areasCleaned += amount;
        batteryPercentage -= amount*energyPerArea;
        System.out.println(getName() + " cleaned " + amount + " areas");
    }

    @Override
    public int getCompletedTasks() {
        return areasCleaned;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + " Areas cleaned: " + areasCleaned + ", Battery: " + batteryPercentage);
    }
}
