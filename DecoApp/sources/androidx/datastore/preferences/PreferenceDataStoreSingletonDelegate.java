package androidx.datastore.preferences;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.datastore.core.c;
import androidx.datastore.core.d;
import androidx.datastore.preferences.core.PreferenceDataStoreFactory;
import androidx.datastore.preferences.core.a;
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

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001BI\b\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r\u0012\u001e\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u00120\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b!\u0010\"J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00022\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR,\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00130\u00120\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/datastore/preferences/PreferenceDataStoreSingletonDelegate;", "Lkotlin/properties/e;", "Landroid/content/Context;", "Landroidx/datastore/core/d;", "Landroidx/datastore/preferences/core/a;", "thisRef", "Lkotlin/reflect/n;", "property", "d", "", "a", "Ljava/lang/String;", "name", "Lc0/b;", "b", "Lc0/b;", "corruptionHandler", "Lkotlin/Function1;", "", "Landroidx/datastore/core/c;", "c", "Lgm/l;", "produceMigrations", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "e", "Ljava/lang/Object;", "lock", "f", "Landroidx/datastore/core/d;", "INSTANCE", "<init>", "(Ljava/lang/String;Lc0/b;Lgm/l;Lkotlinx/coroutines/CoroutineScope;)V", "datastore-preferences_release"}, k = 1, mv = {1, 5, 1})
public final class PreferenceDataStoreSingletonDelegate implements e<Context, d<a>> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f10413a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final b<a> f10414b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final l<Context, List<c<a>>> f10415c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final CoroutineScope f10416d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Object f10417e = new Object();
    @Nullable
    @GuardedBy("lock")

    /* renamed from: f  reason: collision with root package name */
    private volatile d<a> f10418f;

    public PreferenceDataStoreSingletonDelegate(@NotNull String str, @Nullable b<a> bVar, @NotNull l<? super Context, ? extends List<? extends c<a>>> lVar, @NotNull CoroutineScope coroutineScope) {
        f0.p(str, "name");
        f0.p(lVar, "produceMigrations");
        f0.p(coroutineScope, e.f17504e);
        this.f10413a = str;
        this.f10414b = bVar;
        this.f10415c = lVar;
        this.f10416d = coroutineScope;
    }

    @NotNull
    /* renamed from: d */
    public d<a> a(@NotNull Context context, @NotNull n<?> nVar) {
        d<a> dVar;
        f0.p(context, "thisRef");
        f0.p(nVar, "property");
        d<a> dVar2 = this.f10418f;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (this.f10417e) {
            if (this.f10418f == null) {
                Context applicationContext = context.getApplicationContext();
                PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.f10427a;
                b<a> bVar = this.f10414b;
                l<Context, List<c<a>>> lVar = this.f10415c;
                f0.o(applicationContext, "applicationContext");
                this.f10418f = preferenceDataStoreFactory.c(bVar, lVar.invoke(applicationContext), this.f10416d, new PreferenceDataStoreSingletonDelegate$getValue$1$1(applicationContext, this));
            }
            dVar = this.f10418f;
            f0.m(dVar);
        }
        return dVar;
    }
}
