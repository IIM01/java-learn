public final class ImmutableClass {
    private final MutableClass mutableClass;

    public ImmutableClass(MutableClass mutableClass){
        this.mutableClass = new MutableClass(mutableClass);
    }

    public MutableClass getMutableClass() {
        return new MutableClass(this.mutableClass);
    }
}
