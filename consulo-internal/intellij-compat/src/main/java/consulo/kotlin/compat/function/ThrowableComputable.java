package consulo.kotlin.compat.function;

/** IntelliJ's {@code ThrowableComputable} (Consulo dropped its own for ThrowingSupplier, which this one is). */
@FunctionalInterface
public interface ThrowableComputable<T, E extends Throwable> extends ThrowableSupplier<T, E> {
    T compute() throws E;

    @Override
    default T get() {
        return get(RuntimeException::new);
    }

    @Override
    default T getWithException() throws E {
        return compute();
    }
}
