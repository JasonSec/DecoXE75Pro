package cg;

import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f53729a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f53730b;

    public /* synthetic */ f(y yVar, List list) {
        this.f53729a = yVar;
        this.f53730b = list;
    }

    public final Object call() {
        return this.f53729a.S(this.f53730b);
    }
}
