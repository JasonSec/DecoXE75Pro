package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.internal.m;

public abstract class g {

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final g f15199a = new m();

        private a() {
        }
    }

    @NonNull
    public static g a() {
        return a.f15199a;
    }

    @NonNull
    public abstract ServiceWorkerWebSettingsCompat b();

    public abstract void c(@Nullable f fVar);
}
