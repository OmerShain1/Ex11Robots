public class ControlStation
{
    private Robot[] robots;
    private int selectedRobotIndex = 0;


    private Button powerButton;
    private Button nextButton;
    private Dial workDial;

    public ControlStation(Robot[] robots) {
        this.robots = robots;

        powerButton = new Button("power Button");
        powerButton.setListener(() -> robots[selectedRobotIndex].togglePower());


        nextButton = new Button("next Button");
        nextButton.setListener(new Button.OnPressListener() {
            @Override
            public void onPress() {
                if(selectedRobotIndex == robots.length-1){
                    selectedRobotIndex = 0;
                }
                else {
                    selectedRobotIndex++;
                }
                System.out.println("Selected: " + robots[selectedRobotIndex].getName());
            }
        });

        Dial.OnDialListener listener = new Dial.OnDialListener() {
            @Override
            public void onPress() {
                robots[selectedRobotIndex].work(1);
            }

            @Override
            public void onRotate(int amount) {
                robots[selectedRobotIndex].work(amount);
            }
        };
        workDial = new Dial("work Dial");
        workDial.setListener(listener);



    }

    public Robot getSelectedRobot(){
        return robots[selectedRobotIndex];
    }

    public Dial getWorkDial(){
        return workDial;
    }

    public Control[] getControls(){
        return new Control[]{
                powerButton,
                nextButton,
                workDial
        };
    }

    public void printStatus(){
        int sumWork = 0;
        for (Robot robot : robots) {
            robot.printStatus();
            sumWork += robot.getCompletedTasks();
        }
        System.out.println("Sum of work: " + sumWork);
    }


}
