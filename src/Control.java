public abstract class Control
{
    private String name;

    public Control(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void press();
}
