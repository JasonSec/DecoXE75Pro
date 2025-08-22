package androidx.datastore.rxjava2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.datastore.core.c;
import androidx.datastore.core.e;
import androidx.datastore.core.i;
import c0.b;
import gm.a;
import io.reactivex.h0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.rx2.RxSchedulerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B%\b\u0016\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\b&\u0010'B'\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010(\u001a\u00020\u001a\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\b&\u0010)J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006J\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tJ\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fR\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010$¨\u0006*"}, d2 = {"Landroidx/datastore/rxjava2/RxDataStoreBuilder;", "", "T", "Lio/reactivex/h0;", "ioScheduler", "h", "Lc0/b;", "corruptionHandler", "g", "Landroidx/datastore/rxjava2/b;", "rxDataMigration", "e", "Landroidx/datastore/core/c;", "dataMigration", "d", "Landroidx/datastore/rxjava2/RxDataStore;", "f", "Ljava/util/concurrent/Callable;", "Ljava/io/File;", "a", "Ljava/util/concurrent/Callable;", "produceFile", "Landroid/content/Context;", "b", "Landroid/content/Context;", "context", "", "c", "Ljava/lang/String;", "name", "Landroidx/datastore/core/i;", "Landroidx/datastore/core/i;", "serializer", "Lio/reactivex/h0;", "Lc0/b;", "", "Ljava/util/List;", "dataMigrations", "<init>", "(Ljava/util/concurrent/Callable;Landroidx/datastore/core/i;)V", "fileName", "(Landroid/content/Context;Ljava/lang/String;Landroidx/datastore/core/i;)V", "datastore-rxjava2_release"}, k = 1, mv = {1, 5, 1})
@SuppressLint({"TopLevelBuilder"})
public final class RxDataStoreBuilder<T> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public Callable<File> f10970a;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public Context f10971b;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public String f10972c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private i<T> f10973d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private h0 f10974e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private b<T> f10975f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<c<T>> f10976g = new ArrayList();

    public RxDataStoreBuilder(@NotNull Context context, @NotNull String str, @NotNull i<T> iVar) {
        f0.p(context, "context");
        f0.p(str, "fileName");
        f0.p(iVar, "serializer");
        h0 d10 = io.reactivex.schedulers.b.d();
        f0.o(d10, "io()");
        this.f10974e = d10;
        this.f10971b = context;
        this.f10972c = str;
        this.f10973d = iVar;
    }

    public RxDataStoreBuilder(@NotNull Callable<File> callable, @NotNull i<T> iVar) {
        f0.p(callable, "produceFile");
        f0.p(iVar, "serializer");
        h0 d10 = io.reactivex.schedulers.b.d();
        f0.o(d10, "io()");
        this.f10974e = d10;
        this.f10970a = callable;
        this.f10973d = iVar;
    }

    @NotNull
    public final RxDataStoreBuilder<T> d(@NotNull c<T> cVar) {
        f0.p(cVar, "dataMigration");
        this.f10976g.add(cVar);
        return this;
    }

    @NotNull
    public final RxDataStoreBuilder<T> e(@NotNull b<T> bVar) {
        f0.p(bVar, "rxDataMigration");
        this.f10976g.add(new DataMigrationFromRxDataMigration(bVar));
        return this;
    }

    @NotNull
    public final RxDataStore<T> f() {
        i<T> iVar;
        b<T> bVar;
        List<c<T>> list;
        e eVar;
        a rxDataStoreBuilder$build$delegateDs$2;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(RxSchedulerKt.asCoroutineDispatcher(this.f10974e).plus(JobKt.Job$default((Job) null, 1, (Object) null)));
        if (this.f10970a != null) {
            iVar = this.f10973d;
            f0.m(iVar);
            bVar = this.f10975f;
            list = this.f10976g;
            eVar = e.f10398a;
            rxDataStoreBuilder$build$delegateDs$2 = new RxDataStoreBuilder$build$delegateDs$1(this);
        } else if (this.f10971b == null || this.f10972c == null) {
            throw new IllegalStateException("Either produceFile or context and name must be set. This should never happen.".toString());
        } else {
            iVar = this.f10973d;
            f0.m(iVar);
            bVar = this.f10975f;
            list = this.f10976g;
            eVar = e.f10398a;
            rxDataStoreBuilder$build$delegateDs$2 = new RxDataStoreBuilder$build$delegateDs$2(this);
        }
        return RxDataStore.f10967c.a(eVar.c(iVar, bVar, list, CoroutineScope, rxDataStoreBuilder$build$delegateDs$2), CoroutineScope);
    }

    @NotNull
    public final RxDataStoreBuilder<T> g(@NotNull b<T> bVar) {
        f0.p(bVar, "corruptionHandler");
        this.f10975f = bVar;
        return this;
    }

    @NotNull
    public final RxDataStoreBuilder<T> h(@NotNull h0 h0Var) {
        f0.p(h0Var, "ioScheduler");
        this.f10974e = h0Var;
        return this;
    }
}
