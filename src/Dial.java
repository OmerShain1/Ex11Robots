public class Dial extends Control
{

    public interface OnDialListener{
        void onPress();
        void onRotate(int amount);
    }

    private OnDialListener listener;

    public void setListener(OnDialListener listener) {
        this.listener = listener;
    }

    public Dial(String name) {
        super(name);
    }

    public void rotate(int amount){
        if(listener != null){
            listener.onRotate(amount);
        }
    }

    @Override
    public void press() {
        if(listener != null){
            listener.onPress();
        }
    }
}
