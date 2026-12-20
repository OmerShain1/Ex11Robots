public class Button extends Control
{

    public interface OnPressListener{
        void onPress();
    }

    private OnPressListener listener;

    public void setListener(OnPressListener listener) {
        this.listener = listener;
    }

    public Button(String name) {
        super(name);
    }


    @Override
    public void press() {
        if(listener != null){
            listener.onPress();
        }
    }


}
