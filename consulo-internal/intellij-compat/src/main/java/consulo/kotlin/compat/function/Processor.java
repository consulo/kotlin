package consulo.kotlin.compat.function;

import java.util.function.Predicate;

/** IntelliJ's {@code Processor} (Consulo dropped its own for {@link Predicate}, which this one is). */
@FunctionalInterface
public interface Processor<T> extends Predicate<T> {
    boolean process(T t);

    @Override
    default boolean test(T t) {
        return process(t);
    }

    /** The processor of a predicate (itself when it is one). */
    @SuppressWarnings("unchecked")
    static <T> Processor<T> of(Predicate<? super T> predicate) {
        return predicate instanceof Processor<?> processor ? (Processor<T>) processor : predicate::test;
    }
}
