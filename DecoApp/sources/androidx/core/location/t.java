package androidx.core.location;

import android.location.Location;
import androidx.core.util.d;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f9104a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Location f9105b;

    public /* synthetic */ t(d dVar, Location location) {
        this.f9104a = dVar;
        this.f9105b = location;
    }

    public final void run() {
        this.f9104a.accept(this.f9105b);
    }
}
