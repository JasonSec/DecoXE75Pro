package dagger.hilt.android.internal.lifecycle;

import java.io.Closeable;

public final /* synthetic */ class c implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f80214a;

    public /* synthetic */ c(h hVar) {
        this.f80214a = hVar;
    }

    public final void close() {
        this.f80214a.c();
    }
}
