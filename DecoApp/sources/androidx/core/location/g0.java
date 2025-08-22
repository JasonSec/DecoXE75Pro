package androidx.core.location;

import android.location.Location;
import androidx.core.util.d;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f9071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Location f9072b;

    public /* synthetic */ g0(d dVar, Location location) {
        this.f9071a = dVar;
        this.f9072b = location;
    }

    public final void run() {
        this.f9071a.accept(this.f9072b);
    }
}
