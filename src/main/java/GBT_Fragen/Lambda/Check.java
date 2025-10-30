package GBT_Fragen.Lambda;
@FunctionalInterface
public interface Check<T> {
    boolean test(T t);
}
