package androidx.activity;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.core.os.BuildCompat;
import androidx.core.util.d;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    private boolean f109a;

    /* renamed from: b  reason: collision with root package name */
    private CopyOnWriteArrayList<f> f110b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private d<Boolean> f111c;

    public l(boolean z10) {
        this.f109a = z10;
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull f fVar) {
        this.f110b.add(fVar);
    }

    @MainThread
    public abstract void e();

    @MainThread
    public final boolean f() {
        return this.f109a;
    }

    @MainThread
    public final void g() {
        Iterator<f> it2 = this.f110b.iterator();
        while (it2.hasNext()) {
            it2.next().cancel();
        }
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull f fVar) {
        this.f110b.remove(fVar);
    }

    @MainThread
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public final void i(boolean z10) {
        this.f109a = z10;
        d<Boolean> dVar = this.f111c;
        if (dVar != null) {
            dVar.accept(Boolean.valueOf(z10));
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@Nullable d<Boolean> dVar) {
        this.f111c = dVar;
    }
}
