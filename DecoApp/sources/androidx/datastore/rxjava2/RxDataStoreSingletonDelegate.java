package androidx.datastore.rxjava2;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.datastore.core.c;
import androidx.datastore.core.i;
import c0.b;
import gm.l;
import io.reactivex.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.properties.e;
import kotlin.reflect.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003BY\b\u0000\u0012\u0006\u0010\r\u001a\u00020\n\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012\u0012 \b\u0002\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00160\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b%\u0010&J#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u00042\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R,\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Landroidx/datastore/rxjava2/RxDataStoreSingletonDelegate;", "", "T", "Lkotlin/properties/e;", "Landroid/content/Context;", "Landroidx/datastore/rxjava2/RxDataStore;", "thisRef", "Lkotlin/reflect/n;", "property", "c", "", "a", "Ljava/lang/String;", "fileName", "Landroidx/datastore/core/i;", "b", "Landroidx/datastore/core/i;", "serializer", "Lc0/b;", "Lc0/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Landroidx/datastore/core/c;", "d", "Lgm/l;", "produceMigrations", "Lio/reactivex/h0;", "e", "Lio/reactivex/h0;", "scheduler", "f", "Ljava/lang/Object;", "lock", "g", "Landroidx/datastore/rxjava2/RxDataStore;", "INSTANCE", "<init>", "(Ljava/lang/String;Landroidx/datastore/core/i;Lc0/b;Lgm/l;Lio/reactivex/h0;)V", "datastore-rxjava2_release"}, k = 1, mv = {1, 5, 1})
public final class RxDataStoreSingletonDelegate<T> implements e<Context, RxDataStore<T>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f10978a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i<T> f10979b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final b<T> f10980c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final l<Context, List<c<T>>> f10981d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final h0 f10982e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Object f10983f;
    @Nullable
    @GuardedBy("lock")

    /* renamed from: g  reason: collision with root package name */
    private volatile RxDataStore<T> f10984g;

    public RxDataStoreSingletonDelegate(@NotNull String str, @NotNull i<T> iVar, @Nullable b<T> bVar, @NotNull l<? super Context, ? extends List<? extends c<T>>> lVar, @NotNull h0 h0Var) {
        f0.p(str, "fileName");
        f0.p(iVar, "serializer");
        f0.p(lVar, "produceMigrations");
        f0.p(h0Var, "scheduler");
        this.f10978a = str;
        this.f10979b = iVar;
        this.f10980c = bVar;
        this.f10981d = lVar;
        this.f10982e = h0Var;
        this.f10983f = new Object();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RxDataStoreSingletonDelegate(String str, i iVar, b bVar, l lVar, h0 h0Var, int i10, u uVar) {
        this(str, iVar, bVar, (i10 & 8) != 0 ? AnonymousClass1.f10985a : lVar, h0Var);
    }

    @NotNull
    /* renamed from: c */
    public RxDataStore<T> a(@NotNull Context context, @NotNull n<?> nVar) {
        RxDataStore<T> rxDataStore;
        f0.p(context, "thisRef");
        f0.p(nVar, "property");
        RxDataStore<T> rxDataStore2 = this.f10984g;
        if (rxDataStore2 != null) {
            return rxDataStore2;
        }
        synchronized (this.f10983f) {
            if (this.f10984g == null) {
                Context applicationContext = context.getApplicationContext();
                f0.o(applicationContext, "applicationContext");
                RxDataStoreBuilder rxDataStoreBuilder = new RxDataStoreBuilder(applicationContext, this.f10978a, this.f10979b);
                rxDataStoreBuilder.h(this.f10982e);
                for (c d10 : this.f10981d.invoke(applicationContext)) {
                    rxDataStoreBuilder.d(d10);
                }
                b<T> bVar = this.f10980c;
                if (bVar != null) {
                    rxDataStoreBuilder.g(bVar);
                }
                this.f10984g = rxDataStoreBuilder.f();
            }
            rxDataStore = this.f10984g;
            f0.m(rxDataStore);
        }
        return rxDataStore;
    }
}
