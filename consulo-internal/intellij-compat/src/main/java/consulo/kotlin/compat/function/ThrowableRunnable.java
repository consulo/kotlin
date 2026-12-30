package consulo.kotlin.compat.function;

import consulo.util.lang.function.ThrowingRunnable;

/** IntelliJ's {@code ThrowableRunnable}: Consulo's {@link ThrowingRunnable}, whose method has another name. Its exceptions are not declared. */
@FunctionalInterface
public interface ThrowableRunnable<E extends Throwable> extends ThrowingRunnable<E> {
    @Override
    void run();

    @Override
    default void runWithException() throws E {
        run();
    }
}
