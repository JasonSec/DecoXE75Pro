package io.reactivex.exceptions;

import io.reactivex.annotations.NonNull;
import io.reactivex.internal.util.ExceptionHelper;

public final class a {
    private a() {
        throw new IllegalStateException("No instances!");
    }

    @NonNull
    public static RuntimeException a(@NonNull Throwable th2) {
        throw ExceptionHelper.f(th2);
    }

    public static void b(@NonNull Throwable th2) {
        if (th2 instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th2);
        } else if (th2 instanceof ThreadDeath) {
            throw ((ThreadDeath) th2);
        } else if (th2 instanceof LinkageError) {
            throw ((LinkageError) th2);
        }
    }
}
