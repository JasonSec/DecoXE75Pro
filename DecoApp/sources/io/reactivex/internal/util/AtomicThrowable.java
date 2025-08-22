package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th2) {
        return ExceptionHelper.a(this, th2);
    }

    public boolean isTerminated() {
        return get() == ExceptionHelper.f90335a;
    }

    public Throwable terminate() {
        return ExceptionHelper.c(this);
    }
}
