package androidx.appsearch.localstorage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.app.d;
import androidx.appsearch.app.j;
import androidx.appsearch.app.o;
import androidx.appsearch.app.s;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.core.util.r;
import e3.a;
import i.b;
import java.util.concurrent.Executor;

class g implements j {

    /* renamed from: a  reason: collision with root package name */
    private final b f2018a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f2019b;

    /* renamed from: c  reason: collision with root package name */
    private final d f2020c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f2021d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2022e = false;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final c f2023f;

    g(@NonNull b bVar, @NonNull Executor executor, @NonNull d dVar, @NonNull Context context, @Nullable c cVar) {
        this.f2018a = (b) r.l(bVar);
        this.f2019b = (Executor) r.l(executor);
        this.f2020c = (d) r.l(dVar);
        this.f2021d = (Context) r.l(context);
        this.f2023f = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void c() throws Exception {
        throw new AppSearchException(8, this.f2021d.getPackageName() + " does not have access to report system usage");
    }

    @NonNull
    public s E(@NonNull String str, @NonNull SearchSpec searchSpec) {
        r.l(str);
        r.l(searchSpec);
        r.o(!this.f2022e, "GlobalSearchSession has already been closed");
        return new r(this.f2018a, this.f2019b, this.f2021d.getPackageName(), (String) null, str, searchSpec, this.f2023f);
    }

    public void close() {
        this.f2022e = true;
    }

    @NonNull
    public d k() {
        return this.f2020c;
    }

    @NonNull
    public a<Void> q0(@NonNull o oVar) {
        r.l(oVar);
        r.o(!this.f2022e, "GlobalSearchSession has already been closed");
        return b.b(this.f2019b, new f(this));
    }
}
