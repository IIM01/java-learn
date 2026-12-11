//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MutableClass mutableClass = new MutableClass(23);
        ImmutableClass immutableClass = new ImmutableClass(mutableClass);

        System.out.println("После создания");
        System.out.println("Оригинальный: " + mutableClass);
        System.out.println("Внутри Immutable: " + immutableClass.getMutableClass());
        System.out.println();

        // Меняем оригинальный мутабельный класс
        mutableClass.setValue(46);
        System.out.println("После изменения оригинального мутабельного класса");
        System.out.println("Оригинальный: " + mutableClass);
        System.out.println("Внутри Immutable: " + immutableClass.getMutableClass());
        System.out.println();

        // Пытаемся изменить мутабельный класс внутри иммутабельного
        MutableClass leakedClass = immutableClass.getMutableClass();
        leakedClass.setValue(46);
        System.out.println("После попытки изменения внутреннего мутабельного класса");
        System.out.println("Внутри Immutable: " + immutableClass.getMutableClass());
    }
}