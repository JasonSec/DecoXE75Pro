package androidx.appsearch.localstorage;

import androidx.appsearch.app.SearchSpec;
import java.util.concurrent.Callable;

public final /* synthetic */ class a0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0 f1966a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1967b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SearchSpec f1968c;

    public /* synthetic */ a0(f0 f0Var, String str, SearchSpec searchSpec) {
        this.f1966a = f0Var;
        this.f1967b = str;
        this.f1968c = searchSpec;
    }

    public final Object call() {
        return this.f1966a.b0(this.f1967b, this.f1968c);
    }
}
