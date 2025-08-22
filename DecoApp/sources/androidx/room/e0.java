package androidx.room;

import java.util.List;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f13954a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f13955b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f13956c;

    public /* synthetic */ e0(f0 f0Var, String str, List list) {
        this.f13954a = f0Var;
        this.f13955b = str;
        this.f13956c = list;
    }

    public final void run() {
        f0.I(this.f13954a, this.f13955b, this.f13956c);
    }
}
