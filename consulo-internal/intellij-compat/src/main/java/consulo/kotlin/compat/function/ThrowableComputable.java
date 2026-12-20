package consulo.kotlin.compat.function;

/** IntelliJ's {@code ThrowableComputable} (Consulo dropped its own for ThrowableSupplier, which this one is). */
@FunctionalInterface
public interface ThrowableComputable<T, E extends Throwable> extends consulo.util.lang.function.ThrowableSupplier<T, E> {
    T compute() throws E;

    @Override
    default T get() throws E {
        return compute();
    }
}
