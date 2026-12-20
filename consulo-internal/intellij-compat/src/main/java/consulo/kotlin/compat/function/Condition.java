package consulo.kotlin.compat.function;

import java.util.function.Predicate;

/** IntelliJ's {@code Condition} (Consulo dropped its own for {@link Predicate}, which this one is). */
@FunctionalInterface
public interface Condition<T> extends Predicate<T> {
    boolean value(T t);

    @Override
    default boolean test(T t) {
        return value(t);
    }

    Condition<Object> NOT_NULL = object -> object != null;
    @SuppressWarnings("rawtypes")
    Condition TRUE = object -> true;
    @SuppressWarnings("rawtypes")
    Condition FALSE = object -> false;
}
