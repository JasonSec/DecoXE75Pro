package androidx.activity.contextaware;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Set<c> f100a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    private volatile Context f101b;

    public void a(@NonNull c cVar) {
        if (this.f101b != null) {
            cVar.a(this.f101b);
        }
        this.f100a.add(cVar);
    }

    public void b() {
        this.f101b = null;
    }

    public void c(@NonNull Context context) {
        this.f101b = context;
        for (c a10 : this.f100a) {
            a10.a(context);
        }
    }

    @Nullable
    public Context d() {
        return this.f101b;
    }

    public void e(@NonNull c cVar) {
        this.f100a.remove(cVar);
    }
}
