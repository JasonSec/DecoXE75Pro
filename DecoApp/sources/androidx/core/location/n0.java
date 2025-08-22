package androidx.core.location;

import androidx.core.location.v;
import java.util.List;

public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.l f9087a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f9088b;

    public /* synthetic */ n0(v.l lVar, List list) {
        this.f9087a = lVar;
        this.f9088b = list;
    }

    public final void run() {
        this.f9087a.j(this.f9088b);
    }
}
