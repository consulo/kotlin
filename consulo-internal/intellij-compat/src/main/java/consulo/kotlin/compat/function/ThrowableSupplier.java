package consulo.kotlin.compat.function;

import consulo.util.lang.function.ThrowingSupplier;

/** The {@code ThrowableSupplier} of the stubs: Consulo's {@link ThrowingSupplier}, whose method has another name. Its exceptions are not declared. */
@FunctionalInterface
public interface ThrowableSupplier<T, E extends Throwable> extends ThrowingSupplier<T, E> {
    @Override
    T get();

    @Override
    default T getWithException() throws E {
        return get();
    }
}
