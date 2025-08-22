package androidx.appsearch.localstorage;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.app.q;
import androidx.appsearch.app.s;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.localstorage.stats.SearchStats;
import i.b;
import j.a;
import java.util.List;
import java.util.concurrent.Executor;

class r implements s {

    /* renamed from: a  reason: collision with root package name */
    private final b f2051a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f2052b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f2053c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f2054d;

    /* renamed from: e  reason: collision with root package name */
    private final String f2055e;

    /* renamed from: f  reason: collision with root package name */
    private final SearchSpec f2056f;

    /* renamed from: g  reason: collision with root package name */
    private long f2057g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2058h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2059i = false;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private final c f2060j;

    /* renamed from: k  reason: collision with root package name */
    private int f2061k = 3;

    r(@NonNull b bVar, @NonNull Executor executor, @Nullable String str, @Nullable String str2, @NonNull String str3, @NonNull SearchSpec searchSpec, @Nullable c cVar) {
        this.f2051a = (b) androidx.core.util.r.l(bVar);
        this.f2052b = (Executor) androidx.core.util.r.l(executor);
        this.f2053c = str;
        this.f2054d = str2;
        this.f2055e = (String) androidx.core.util.r.l(str3);
        this.f2056f = (SearchSpec) androidx.core.util.r.l(searchSpec);
        this.f2060j = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object e() throws Exception {
        this.f2051a.x0(this.f2053c, this.f2057g);
        this.f2059i = true;
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List g() throws Exception {
        androidx.appsearch.app.r rVar;
        SearchStats.a aVar;
        if (this.f2058h) {
            this.f2058h = false;
            String str = this.f2053c;
            if (str != null) {
                String str2 = this.f2054d;
                if (str2 == null) {
                    this.f2061k = 2;
                    rVar = this.f2051a.l0(this.f2055e, this.f2056f, str, (a) null, Process.myUid(), false, this.f2060j);
                } else {
                    this.f2061k = 1;
                    rVar = this.f2051a.g1(str, str2, this.f2055e, this.f2056f, this.f2060j);
                }
            } else {
                throw new AppSearchException(3, "Invalid null package name for query");
            }
        } else {
            if (this.f2060j != null) {
                aVar = new SearchStats.a(this.f2061k, this.f2053c);
                String str3 = this.f2054d;
                if (str3 != null) {
                    aVar.c(str3);
                }
            } else {
                aVar = null;
            }
            androidx.appsearch.app.r I = this.f2051a.I(this.f2053c, this.f2057g, aVar);
            c cVar = this.f2060j;
            if (!(cVar == null || aVar == null)) {
                cVar.c(aVar.a());
            }
            rVar = I;
        }
        this.f2057g = rVar.b();
        return rVar.c();
    }

    public void close() {
        if (!this.f2059i) {
            b.b(this.f2052b, new q(this));
        }
    }

    @NonNull
    public e3.a<List<q>> g0() {
        androidx.core.util.r.o(!this.f2059i, "SearchResults has already been closed");
        return b.b(this.f2052b, new p(this));
    }
}
