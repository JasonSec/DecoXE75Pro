package androidx.datastore.preferences.core;

import androidx.datastore.core.d;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\n\u001a\u00020\u000221\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Landroidx/datastore/preferences/core/PreferenceDataStore;", "Landroidx/datastore/core/d;", "Landroidx/datastore/preferences/core/a;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/c;", "", "transform", "a", "(Lgm/p;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Landroidx/datastore/core/d;", "delegate", "Lkotlinx/coroutines/flow/Flow;", "getData", "()Lkotlinx/coroutines/flow/Flow;", "data", "<init>", "(Landroidx/datastore/core/d;)V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public final class PreferenceDataStore implements d<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<a> f10426a;

    public PreferenceDataStore(@NotNull d<a> dVar) {
        f0.p(dVar, "delegate");
        this.f10426a = dVar;
    }

    @Nullable
    public Object a(@NotNull p<? super a, ? super c<? super a>, ? extends Object> pVar, @NotNull c<? super a> cVar) {
        return this.f10426a.a(new PreferenceDataStore$updateData$2(pVar, (c<? super PreferenceDataStore$updateData$2>) null), cVar);
    }

    @NotNull
    public Flow<a> getData() {
        return this.f10426a.getData();
    }
}
