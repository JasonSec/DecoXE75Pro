package androidx.core.location;

import android.location.Location;
import androidx.core.location.v;

public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.l f9091a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Location f9092b;

    public /* synthetic */ p0(v.l lVar, Location location) {
        this.f9091a = lVar;
        this.f9092b = location;
    }

    public final void run() {
        this.f9091a.i(this.f9092b);
    }
}
