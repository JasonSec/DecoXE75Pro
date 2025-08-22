package androidx.core.location;

import android.os.Bundle;
import androidx.core.location.v;

public final /* synthetic */ class q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.l f9093a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f9094b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f9095c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Bundle f9096d;

    public /* synthetic */ q0(v.l lVar, String str, int i10, Bundle bundle) {
        this.f9093a = lVar;
        this.f9094b = str;
        this.f9095c = i10;
        this.f9096d = bundle;
    }

    public final void run() {
        this.f9093a.m(this.f9094b, this.f9095c, this.f9096d);
    }
}
