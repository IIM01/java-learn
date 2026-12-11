public class MutableClass {
    private int value;

    public MutableClass(int value){
        this.value = value;
    }
    public MutableClass(MutableClass mutableClass){
        this.value = mutableClass.value;
    }

    public int getValue() {
        return this.value;
    }
    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return super.toString() + " value: " + this.value;
    }
}
