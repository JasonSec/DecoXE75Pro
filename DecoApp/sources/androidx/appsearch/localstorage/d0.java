package androidx.appsearch.localstorage;

import androidx.appsearch.app.m;
import java.util.concurrent.Callable;

public final /* synthetic */ class d0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f1999a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f2000b;

    public /* synthetic */ d0(f0 f0Var, m mVar) {
        this.f1999a = f0Var;
        this.f2000b = mVar;
    }

    public final Object call() {
        return this.f1999a.R(this.f2000b);
    }
}
