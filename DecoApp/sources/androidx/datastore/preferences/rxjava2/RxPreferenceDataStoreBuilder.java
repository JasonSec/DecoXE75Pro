package androidx.datastore.preferences.rxjava2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.datastore.core.c;
import androidx.datastore.core.d;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.a;
import androidx.datastore.rxjava2.RxDataStore;
import c0.b;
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

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b!\u0010\"B\u0019\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b!\u0010#J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\b\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010\u000b\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tJ\u0014\u0010\u000e\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fR\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Landroidx/datastore/preferences/rxjava2/RxPreferenceDataStoreBuilder;", "", "Lio/reactivex/h0;", "ioScheduler", "e", "Lc0/b;", "Landroidx/datastore/preferences/core/a;", "corruptionHandler", "d", "Landroidx/datastore/rxjava2/b;", "rxDataMigration", "b", "Landroidx/datastore/core/c;", "dataMigration", "a", "Landroidx/datastore/rxjava2/RxDataStore;", "c", "Ljava/util/concurrent/Callable;", "Ljava/io/File;", "Ljava/util/concurrent/Callable;", "produceFile", "Landroid/content/Context;", "Landroid/content/Context;", "context", "", "Ljava/lang/String;", "name", "Lio/reactivex/h0;", "Lc0/b;", "", "f", "Ljava/util/List;", "dataMigrations", "<init>", "(Ljava/util/concurrent/Callable;)V", "(Landroid/content/Context;Ljava/lang/String;)V", "datastore-preferences-rxjava2_release"}, k = 1, mv = {1, 5, 1})
@SuppressLint({"TopLevelBuilder"})
public final class RxPreferenceDataStoreBuilder {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Callable<File> f10953a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Context f10954b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f10955c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private h0 f10956d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private b<a> f10957e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final List<c<a>> f10958f = new ArrayList();

    public RxPreferenceDataStoreBuilder(@NotNull Context context, @NotNull String str) {
        f0.p(context, "context");
        f0.p(str, "name");
        h0 d10 = io.reactivex.schedulers.b.d();
        f0.o(d10, "io()");
        this.f10956d = d10;
        this.f10954b = context;
        this.f10955c = str;
    }

    public RxPreferenceDataStoreBuilder(@NotNull Callable<File> callable) {
        f0.p(callable, "produceFile");
        h0 d10 = io.reactivex.schedulers.b.d();
        f0.o(d10, "io()");
        this.f10956d = d10;
        this.f10953a = callable;
    }

    @NotNull
    public final RxPreferenceDataStoreBuilder a(@NotNull c<a> cVar) {
        f0.p(cVar, "dataMigration");
        this.f10958f.add(cVar);
        return this;
    }

    @NotNull
    public final RxPreferenceDataStoreBuilder b(@NotNull androidx.datastore.rxjava2.b<a> bVar) {
        f0.p(bVar, "rxDataMigration");
        this.f10958f.add(new DataMigrationFromRxDataMigration(bVar));
        return this;
    }

    @NotNull
    public final RxDataStore<a> c() {
        d<a> dVar;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(RxSchedulerKt.asCoroutineDispatcher(this.f10956d).plus(JobKt.Job$default((Job) null, 1, (Object) null)));
        Callable<File> callable = this.f10953a;
        Context context = this.f10954b;
        String str = this.f10955c;
        if (callable != null) {
            dVar = PreferenceDataStoreFactory.f10427a.c(this.f10957e, this.f10958f, CoroutineScope, new RxPreferenceDataStoreBuilder$build$delegate$1(callable));
        } else if (context == null || str == null) {
            throw new IllegalStateException("Either produceFile or context and name must be set. This should never happen.".toString());
        } else {
            dVar = PreferenceDataStoreFactory.f10427a.c(this.f10957e, this.f10958f, CoroutineScope, new RxPreferenceDataStoreBuilder$build$delegate$2(context, str));
        }
        return RxDataStore.f10967c.a(dVar, CoroutineScope);
    }

    @NotNull
    public final RxPreferenceDataStoreBuilder d(@NotNull b<a> bVar) {
        f0.p(bVar, "corruptionHandler");
        this.f10957e = bVar;
        return this;
    }

    @NotNull
    public final RxPreferenceDataStoreBuilder e(@NotNull h0 h0Var) {
        f0.p(h0Var, "ioScheduler");
        this.f10956d = h0Var;
        return this;
    }
}
