//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Robot[] robots = {
                new DeliveryRobot("Carrier", 3),
                new CleaningRobot("Cleaner", 10),
                new DeliveryRobot("Mini", 2)
        };

        ControlStation station = new ControlStation(robots);
        Control[] controls = station.getControls();
        Dial dial = station.getWorkDial();

        controls[2].press();
        controls[0].press();
        controls[2].press();
        dial.rotate(3);
        dial.rotate(4);

        controls[1].press();
        dial.rotate(2);
        controls[0].press();
        dial.rotate(6);
        dial.rotate(5);
        dial.rotate(0);

        controls[1].press();
        controls[0].press();
        dial.rotate(2);

        controls[1].press();
        controls[2].press();

        station.printStatus();


        Robot r = new DeliveryRobot("R1", 5);
        Control c = new Dial("Work");

        c.press();

    }
}

/*
Questions:

1.
Robot r = new DeliveryRobot("R1", 5);
Control c = new Dial("Work");

r.work(2); compiles

r.togglePower(); compiles

c.press(); compiles

c.rotate(2); does not compile because Control does not have rotate()

r = new CleaningRobot("R2", 5); compiles

c = new Button("Power"); compiles


2.
A compiles

B does not compile because OnDialListener has 2 methods and the lambda does not implement both,
a correct way to write B:

Dial.OnDialListener listener = new Dial.OnDialListener() {
            @Override
            public void onPress() {

            }

            @Override
            public void onRotate(int amount) {

            }
        };

3.
R1 is ON
R1 delivered 2 package(s)
R1 capacity exceeded
R1 is OFF
R1 is OFF
completed deliveries: 2

the first listener got overriden by the second.

4. it would have to inherit Robot and implement work(), getCompletedTasks() and printStatus().
control elements wouldn't need to be changed because they "don't care" about
which class uses them.

 */