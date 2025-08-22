package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.internal.c;
import androidx.camera.core.m1;

@RequiresApi(21)
public final class r {
    private r() {
    }

    @Nullable
    public static q a(@NonNull m1 m1Var) {
        if (m1Var instanceof c) {
            return ((c) m1Var).f();
        }
        return null;
    }
}
