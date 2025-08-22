package androidx.datastore;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.datastore.core.c;
import androidx.datastore.core.d;
import androidx.datastore.core.i;
import c0.b;
import gm.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.properties.e;
import kotlin.reflect.n;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0002BW\b\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\u0012\u001e\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00160\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&J#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R,\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Landroidx/datastore/DataStoreSingletonDelegate;", "T", "Lkotlin/properties/e;", "Landroid/content/Context;", "Landroidx/datastore/core/d;", "thisRef", "Lkotlin/reflect/n;", "property", "d", "", "a", "Ljava/lang/String;", "fileName", "Landroidx/datastore/core/i;", "b", "Landroidx/datastore/core/i;", "serializer", "Lc0/b;", "c", "Lc0/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Landroidx/datastore/core/c;", "Lgm/l;", "produceMigrations", "Lkotlinx/coroutines/CoroutineScope;", "e", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "f", "Ljava/lang/Object;", "lock", "g", "Landroidx/datastore/core/d;", "INSTANCE", "<init>", "(Ljava/lang/String;Landroidx/datastore/core/i;Lc0/b;Lgm/l;Lkotlinx/coroutines/CoroutineScope;)V", "datastore_release"}, k = 1, mv = {1, 5, 1})
public final class DataStoreSingletonDelegate<T> implements e<Context, d<T>> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f10358a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i<T> f10359b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final b<T> f10360c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final l<Context, List<c<T>>> f10361d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final CoroutineScope f10362e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Object f10363f = new Object();
    @Nullable
    @GuardedBy("lock")

    /* renamed from: g  reason: collision with root package name */
    private volatile d<T> f10364g;

    public DataStoreSingletonDelegate(@NotNull String str, @NotNull i<T> iVar, @Nullable b<T> bVar, @NotNull l<? super Context, ? extends List<? extends c<T>>> lVar, @NotNull CoroutineScope coroutineScope) {
        f0.p(str, "fileName");
        f0.p(iVar, "serializer");
        f0.p(lVar, "produceMigrations");
        f0.p(coroutineScope, e.f17504e);
        this.f10358a = str;
        this.f10359b = iVar;
        this.f10360c = bVar;
        this.f10361d = lVar;
        this.f10362e = coroutineScope;
    }

    @NotNull
    /* renamed from: d */
    public d<T> a(@NotNull Context context, @NotNull n<?> nVar) {
        d<T> dVar;
        f0.p(context, "thisRef");
        f0.p(nVar, "property");
        d<T> dVar2 = this.f10364g;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (this.f10363f) {
            if (this.f10364g == null) {
                Context applicationContext = context.getApplicationContext();
                i<T> iVar = this.f10359b;
                b<T> bVar = this.f10360c;
                l<Context, List<c<T>>> lVar = this.f10361d;
                f0.o(applicationContext, "applicationContext");
                CoroutineScope coroutineScope = this.f10362e;
                this.f10364g = androidx.datastore.core.e.f10398a.c(iVar, bVar, lVar.invoke(applicationContext), coroutineScope, new DataStoreSingletonDelegate$getValue$1$1(applicationContext, this));
            }
            dVar = this.f10364g;
            f0.m(dVar);
        }
        return dVar;
    }
}
