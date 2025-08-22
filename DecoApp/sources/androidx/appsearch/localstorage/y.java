package androidx.appsearch.localstorage;

import androidx.appsearch.app.h;
import java.util.concurrent.Callable;

public final /* synthetic */ class y implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f2290a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f2291b;

    public /* synthetic */ y(f0 f0Var, h hVar) {
        this.f2290a = f0Var;
        this.f2291b = hVar;
    }

    public final Object call() {
        return this.f2290a.M(this.f2291b);
    }
}
