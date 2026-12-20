package consulo.kotlin.compat.function;

import java.util.function.Supplier;

/** IntelliJ's {@code Computable} (Consulo dropped its own for {@link Supplier}, which this one is). */
@FunctionalInterface
public interface Computable<T> extends Supplier<T> {
    T compute();

    @Override
    default T get() {
        return compute();
    }
}
