package io.reactivex.internal.observers;

import java.util.concurrent.atomic.AtomicInteger;
import pl.j;

public abstract class BasicIntQueueDisposable<T> extends AtomicInteger implements j<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    public final boolean offer(T t10) {
        throw new UnsupportedOperationException("Should not be called");
    }

    public final boolean offer(T t10, T t11) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
