public class DeliveryRobot extends Robot
{
    private int capacity;
    private int deliveriesCompleted = 0;

    public DeliveryRobot(String name, int capacity) {
        super(name);
        this.capacity = capacity;
    }

    @Override
    public void work(int amount)
    {
        if(amount <= 0){
            System.out.println("Invalid amount!");
            return;
        }
        if(!isActive()){
            System.out.println(getName() + " is OFF");
            return;
        }
        if(amount>capacity){
            System.out.println("Carrier capacity exceeded");
            return;
        }

        deliveriesCompleted += amount;
        System.out.println("Carrier delivered " + amount +  " package(s)");
    }

    @Override
    public int getCompletedTasks() {
        return deliveriesCompleted;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + ": " + deliveriesCompleted + " deliveries");
    }
}
