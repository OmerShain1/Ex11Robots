public abstract class Robot
{
    private String name;
    private boolean isActive = false;

    public Robot(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return isActive;
    }

    public void togglePower(){
        isActive = !isActive;
        String status = isActive ? " ON":" OFF";
        System.out.println(name + status);
    }

    public abstract void work(int amount);
    public abstract int getCompletedTasks();
    public abstract void printStatus();
}
