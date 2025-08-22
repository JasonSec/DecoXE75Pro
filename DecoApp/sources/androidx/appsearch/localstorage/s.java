package androidx.appsearch.localstorage;

import androidx.appsearch.app.p;
import java.util.concurrent.Callable;

public final /* synthetic */ class s implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f2062a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p f2063b;

    public /* synthetic */ s(f0 f0Var, p pVar) {
        this.f2062a = f0Var;
        this.f2063b = pVar;
    }

    public final Object call() {
        return this.f2062a.d0(this.f2063b);
    }
}
