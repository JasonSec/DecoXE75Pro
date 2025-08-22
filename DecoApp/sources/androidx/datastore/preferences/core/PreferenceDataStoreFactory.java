package androidx.datastore.preferences.core;

import androidx.datastore.core.c;
import androidx.datastore.core.d;
import androidx.datastore.core.e;
import c0.b;
import gm.a;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010JN\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¨\u0006\u0011"}, d2 = {"Landroidx/datastore/preferences/core/PreferenceDataStoreFactory;", "", "Lc0/b;", "Landroidx/datastore/preferences/core/a;", "corruptionHandler", "", "Landroidx/datastore/core/c;", "migrations", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/d;", "c", "<init>", "()V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class PreferenceDataStoreFactory {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final PreferenceDataStoreFactory f10427a = new PreferenceDataStoreFactory();

    private PreferenceDataStoreFactory() {
    }

    public static /* synthetic */ d e(PreferenceDataStoreFactory preferenceDataStoreFactory, b bVar, List list, CoroutineScope coroutineScope, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = null;
        }
        if ((i10 & 2) != 0) {
            list = CollectionsKt__CollectionsKt.F();
        }
        if ((i10 & 4) != 0) {
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        }
        return preferenceDataStoreFactory.c(bVar, list, coroutineScope, aVar);
    }

    @NotNull
    @JvmOverloads
    public final d<a> a(@Nullable b<a> bVar, @NotNull a<? extends File> aVar) {
        f0.p(aVar, "produceFile");
        return e(this, bVar, (List) null, (CoroutineScope) null, aVar, 6, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final d<a> b(@Nullable b<a> bVar, @NotNull List<? extends c<a>> list, @NotNull a<? extends File> aVar) {
        f0.p(list, "migrations");
        f0.p(aVar, "produceFile");
        return e(this, bVar, list, (CoroutineScope) null, aVar, 4, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final d<a> c(@Nullable b<a> bVar, @NotNull List<? extends c<a>> list, @NotNull CoroutineScope coroutineScope, @NotNull a<? extends File> aVar) {
        f0.p(list, "migrations");
        f0.p(coroutineScope, e.f17504e);
        f0.p(aVar, "produceFile");
        return new PreferenceDataStore(e.f10398a.c(d.f10431a, bVar, list, coroutineScope, new PreferenceDataStoreFactory$create$delegate$1(aVar)));
    }

    @NotNull
    @JvmOverloads
    public final d<a> d(@NotNull a<? extends File> aVar) {
        f0.p(aVar, "produceFile");
        return e(this, (b) null, (List) null, (CoroutineScope) null, aVar, 7, (Object) null);
    }
}
