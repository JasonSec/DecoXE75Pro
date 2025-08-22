package androidx.datastore.preferences.rxjava2;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.datastore.core.c;
import androidx.datastore.preferences.core.a;
import androidx.datastore.rxjava2.RxDataStore;
import gm.l;
import io.reactivex.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.properties.e;
import kotlin.reflect.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r\u0012\u001e\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u00120\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b!\u0010\"J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR,\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u00120\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/datastore/preferences/rxjava2/b;", "Lkotlin/properties/e;", "Landroid/content/Context;", "Landroidx/datastore/rxjava2/RxDataStore;", "Landroidx/datastore/preferences/core/a;", "thisRef", "Lkotlin/reflect/n;", "property", "c", "", "a", "Ljava/lang/String;", "fileName", "Lc0/b;", "b", "Lc0/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Landroidx/datastore/core/c;", "Lgm/l;", "produceMigrations", "Lio/reactivex/h0;", "d", "Lio/reactivex/h0;", "scheduler", "", "e", "Ljava/lang/Object;", "lock", "f", "Landroidx/datastore/rxjava2/RxDataStore;", "INSTANCE", "<init>", "(Ljava/lang/String;Lc0/b;Lgm/l;Lio/reactivex/h0;)V", "datastore-preferences-rxjava2_release"}, k = 1, mv = {1, 5, 1})
public final class b implements e<Context, RxDataStore<a>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f10960a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c0.b<a> f10961b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final l<Context, List<c<a>>> f10962c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h0 f10963d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Object f10964e = new Object();
    @Nullable
    @GuardedBy("lock")

    /* renamed from: f  reason: collision with root package name */
    private volatile RxDataStore<a> f10965f;

    public b(@NotNull String str, @Nullable c0.b<a> bVar, @NotNull l<? super Context, ? extends List<? extends c<a>>> lVar, @NotNull h0 h0Var) {
        f0.p(str, "fileName");
        f0.p(lVar, "produceMigrations");
        f0.p(h0Var, "scheduler");
        this.f10960a = str;
        this.f10961b = bVar;
        this.f10962c = lVar;
        this.f10963d = h0Var;
    }

    @NotNull
    /* renamed from: c */
    public RxDataStore<a> a(@NotNull Context context, @NotNull n<?> nVar) {
        RxDataStore<a> rxDataStore;
        f0.p(context, "thisRef");
        f0.p(nVar, "property");
        RxDataStore<a> rxDataStore2 = this.f10965f;
        if (rxDataStore2 != null) {
            return rxDataStore2;
        }
        synchronized (this.f10964e) {
            Context applicationContext = context.getApplicationContext();
            if (this.f10965f == null) {
                f0.o(applicationContext, "applicationContext");
                RxPreferenceDataStoreBuilder rxPreferenceDataStoreBuilder = new RxPreferenceDataStoreBuilder(applicationContext, this.f10960a);
                rxPreferenceDataStoreBuilder.e(this.f10963d);
                for (c a10 : this.f10962c.invoke(applicationContext)) {
                    rxPreferenceDataStoreBuilder.a(a10);
                }
                c0.b<a> bVar = this.f10961b;
                if (bVar != null) {
                    rxPreferenceDataStoreBuilder.d(bVar);
                }
                this.f10965f = rxPreferenceDataStoreBuilder.c();
            }
            rxDataStore = this.f10965f;
            f0.m(rxDataStore);
        }
        return rxDataStore;
    }
}
