package androidx.datastore.core;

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

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012Jb\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¨\u0006\u0013"}, d2 = {"Landroidx/datastore/core/e;", "", "T", "Landroidx/datastore/core/i;", "serializer", "Lc0/b;", "corruptionHandler", "", "Landroidx/datastore/core/c;", "migrations", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/d;", "c", "<init>", "()V", "datastore-core"}, k = 1, mv = {1, 5, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f10398a = new e();

    private e() {
    }

    public static /* synthetic */ d e(e eVar, i iVar, b bVar, List list, CoroutineScope coroutineScope, a aVar, int i10, Object obj) {
        b bVar2 = (i10 & 2) != 0 ? null : bVar;
        if ((i10 & 4) != 0) {
            list = CollectionsKt__CollectionsKt.F();
        }
        List list2 = list;
        if ((i10 & 8) != 0) {
            Dispatchers dispatchers = Dispatchers.INSTANCE;
            coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        }
        return eVar.c(iVar, bVar2, list2, coroutineScope, aVar);
    }

    @NotNull
    @JvmOverloads
    public final <T> d<T> a(@NotNull i<T> iVar, @Nullable b<T> bVar, @NotNull a<? extends File> aVar) {
        f0.p(iVar, "serializer");
        f0.p(aVar, "produceFile");
        return e(this, iVar, bVar, (List) null, (CoroutineScope) null, aVar, 12, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final <T> d<T> b(@NotNull i<T> iVar, @Nullable b<T> bVar, @NotNull List<? extends c<T>> list, @NotNull a<? extends File> aVar) {
        f0.p(iVar, "serializer");
        f0.p(list, "migrations");
        f0.p(aVar, "produceFile");
        return e(this, iVar, bVar, list, (CoroutineScope) null, aVar, 8, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public final <T> d<T> c(@NotNull i<T> iVar, @Nullable b<T> bVar, @NotNull List<? extends c<T>> list, @NotNull CoroutineScope coroutineScope, @NotNull a<? extends File> aVar) {
        f0.p(iVar, "serializer");
        f0.p(list, "migrations");
        f0.p(coroutineScope, e.f17504e);
        f0.p(aVar, "produceFile");
        a aVar2 = bVar;
        if (bVar == null) {
            aVar2 = new c0.a();
        }
        return new SingleProcessDataStore(aVar, iVar, u.l(DataMigrationInitializer.f10365a.b(list)), aVar2, coroutineScope);
    }

    @NotNull
    @JvmOverloads
    public final <T> d<T> d(@NotNull i<T> iVar, @NotNull a<? extends File> aVar) {
        f0.p(iVar, "serializer");
        f0.p(aVar, "produceFile");
        return e(this, iVar, (b) null, (List) null, (CoroutineScope) null, aVar, 14, (Object) null);
    }
}
