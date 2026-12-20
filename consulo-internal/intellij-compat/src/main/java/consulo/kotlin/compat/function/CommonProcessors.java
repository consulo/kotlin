package consulo.kotlin.compat.function;

import consulo.util.collection.HashingStrategy;
import consulo.util.collection.Sets;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.function.Predicate;

/** IntelliJ's {@code CommonProcessors}, whose processors are IntelliJ {@link Processor}s (Consulo's are predicates). */
public final class CommonProcessors {
    private CommonProcessors() {
    }

    public static class CollectProcessor<T> implements Processor<T> {
        private final Collection<T> myCollection;

        public CollectProcessor(Collection<T> collection) {
            myCollection = collection;
        }

        public CollectProcessor() {
            this(new ArrayList<>());
        }

        @Override
        public boolean process(T t) {
            if (accept(t)) {
                myCollection.add(t);
            }
            return true;
        }

        protected boolean accept(T t) {
            return true;
        }

        public T[] toArray(T[] a) {
            return myCollection.toArray(a);
        }

        public Collection<T> getResults() {
            return myCollection;
        }
    }

    public abstract static class FindProcessor<T> implements Processor<T> {
        private T myValue;

        public boolean isFound() {
            return myValue != null;
        }

        public T getFoundValue() {
            return myValue;
        }

        public T reset() {
            T prev = myValue;
            myValue = null;
            return prev;
        }

        @Override
        public boolean process(T t) {
            if (accept(t)) {
                myValue = t;
                return false;
            }
            return true;
        }

        protected abstract boolean accept(T t);
    }

    public static class FindFirstProcessor<T> extends FindProcessor<T> {
        @Override
        protected boolean accept(T t) {
            return true;
        }
    }

    public static class UniqueProcessor<T> implements Processor<T> {
        private final Set<T> myProcessedElements;
        private final Predicate<? super T> myDelegate;

        public UniqueProcessor(Predicate<? super T> delegate) {
            myDelegate = delegate;
            myProcessedElements = new java.util.HashSet<>();
        }

        public UniqueProcessor(Predicate<? super T> delegate, HashingStrategy<T> strategy) {
            myDelegate = delegate;
            myProcessedElements = Sets.newHashSet(strategy);
        }

        @Override
        public boolean process(T t) {
            synchronized (myProcessedElements) {
                if (!myProcessedElements.add(t)) {
                    return true;
                }
            }
            return myDelegate.test(t);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> Processor<T> alwaysTrue() {
        return (Processor<T>) ALWAYS_TRUE;
    }

    @SuppressWarnings("unchecked")
    public static <T> Processor<T> alwaysFalse() {
        return (Processor<T>) ALWAYS_FALSE;
    }

    private static final Processor<Object> ALWAYS_TRUE = t -> true;
    private static final Processor<Object> ALWAYS_FALSE = t -> false;
}
