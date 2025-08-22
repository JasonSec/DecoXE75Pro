package io.reactivex.internal.operators.observable;

import io.reactivex.annotations.Nullable;
import io.reactivex.e0;
import io.reactivex.g0;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.z;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import ol.o;
import pl.j;

public final class ObservableScalarXMap {

    public static final class ScalarDisposable<T> extends AtomicInteger implements j<T>, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final g0<? super T> observer;
        final T value;

        public ScalarDisposable(g0<? super T> g0Var, T t10) {
            this.observer = g0Var;
            this.value = t10;
        }

        public void clear() {
            lazySet(3);
        }

        public void dispose() {
            set(3);
        }

        public boolean isDisposed() {
            return get() == 3;
        }

        public boolean isEmpty() {
            return get() != 1;
        }

        public boolean offer(T t10) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        public boolean offer(T t10, T t11) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Nullable
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        public int requestFusion(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }
    }

    static final class a<T, R> extends z<R> {

        /* renamed from: a  reason: collision with root package name */
        final T f89385a;

        /* renamed from: b  reason: collision with root package name */
        final o<? super T, ? extends e0<? extends R>> f89386b;

        a(T t10, o<? super T, ? extends e0<? extends R>> oVar) {
            this.f89385a = t10;
            this.f89386b = oVar;
        }

        public void subscribeActual(g0<? super R> g0Var) {
            try {
                e0 e0Var = (e0) io.reactivex.internal.functions.a.g(this.f89386b.apply(this.f89385a), "The mapper returned a null ObservableSource");
                if (e0Var instanceof Callable) {
                    try {
                        Object call = ((Callable) e0Var).call();
                        if (call == null) {
                            EmptyDisposable.complete((g0<?>) g0Var);
                            return;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(g0Var, call);
                        g0Var.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        EmptyDisposable.error(th2, (g0<?>) g0Var);
                    }
                } else {
                    e0Var.subscribe(g0Var);
                }
            } catch (Throwable th3) {
                EmptyDisposable.error(th3, (g0<?>) g0Var);
            }
        }
    }

    private ObservableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> z<U> a(T t10, o<? super T, ? extends e0<? extends U>> oVar) {
        return io.reactivex.plugins.a.R(new a(t10, oVar));
    }

    public static <T, R> boolean b(e0<T> e0Var, g0<? super R> g0Var, o<? super T, ? extends e0<? extends R>> oVar) {
        if (!(e0Var instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) e0Var).call();
            if (call == null) {
                EmptyDisposable.complete((g0<?>) g0Var);
                return true;
            }
            e0 e0Var2 = (e0) io.reactivex.internal.functions.a.g(oVar.apply(call), "The mapper returned a null ObservableSource");
            if (e0Var2 instanceof Callable) {
                Object call2 = ((Callable) e0Var2).call();
                if (call2 == null) {
                    EmptyDisposable.complete((g0<?>) g0Var);
                    return true;
                }
                ScalarDisposable scalarDisposable = new ScalarDisposable(g0Var, call2);
                g0Var.onSubscribe(scalarDisposable);
                scalarDisposable.run();
            } else {
                e0Var2.subscribe(g0Var);
            }
            return true;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            EmptyDisposable.error(th2, (g0<?>) g0Var);
            return true;
        }
    }
}
