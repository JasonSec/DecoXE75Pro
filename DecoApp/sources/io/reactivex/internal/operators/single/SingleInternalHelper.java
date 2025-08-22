package io.reactivex.internal.operators.single;

import io.reactivex.j;
import io.reactivex.o0;
import io.reactivex.z;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import ol.o;

public final class SingleInternalHelper {

    enum NoSuchElementCallable implements Callable<NoSuchElementException> {
        INSTANCE;

        public NoSuchElementException call() throws Exception {
            return new NoSuchElementException();
        }
    }

    enum ToFlowable implements o<o0, org.reactivestreams.o> {
        INSTANCE;

        public org.reactivestreams.o apply(o0 o0Var) {
            return new SingleToFlowable(o0Var);
        }
    }

    enum ToObservable implements o<o0, z> {
        INSTANCE;

        public z apply(o0 o0Var) {
            return new SingleToObservable(o0Var);
        }
    }

    static final class a<T> implements Iterable<j<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Iterable<? extends o0<? extends T>> f90027a;

        a(Iterable<? extends o0<? extends T>> iterable) {
            this.f90027a = iterable;
        }

        public Iterator<j<T>> iterator() {
            return new b(this.f90027a.iterator());
        }
    }

    static final class b<T> implements Iterator<j<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<? extends o0<? extends T>> f90028a;

        b(Iterator<? extends o0<? extends T>> it2) {
            this.f90028a = it2;
        }

        /* renamed from: a */
        public j<T> next() {
            return new SingleToFlowable((o0) this.f90028a.next());
        }

        public boolean hasNext() {
            return this.f90028a.hasNext();
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private SingleInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Callable<NoSuchElementException> a() {
        return NoSuchElementCallable.INSTANCE;
    }

    public static <T> Iterable<? extends j<T>> b(Iterable<? extends o0<? extends T>> iterable) {
        return new a(iterable);
    }

    public static <T> o<o0<? extends T>, org.reactivestreams.o<? extends T>> c() {
        return ToFlowable.INSTANCE;
    }

    public static <T> o<o0<? extends T>, z<? extends T>> d() {
        return ToObservable.INSTANCE;
    }
}
