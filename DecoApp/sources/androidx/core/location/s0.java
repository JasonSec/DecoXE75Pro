package androidx.core.location;

import android.location.GnssStatus;
import androidx.core.location.v;
import java.util.concurrent.Executor;

public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.m f9101a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f9102b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ GnssStatus f9103c;

    public /* synthetic */ s0(v.m mVar, Executor executor, GnssStatus gnssStatus) {
        this.f9101a = mVar;
        this.f9102b = executor;
        this.f9103c = gnssStatus;
    }

    public final void run() {
        this.f9101a.f(this.f9102b, this.f9103c);
    }
}
