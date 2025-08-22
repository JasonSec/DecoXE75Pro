package androidx.datastore.rxjava2;

import android.content.Context;
import androidx.datastore.core.c;
import androidx.datastore.core.i;
import c0.b;
import gm.l;
import io.reactivex.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.properties.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001av\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00062 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n0\b2\b\b\u0002\u0010\u000e\u001a\u00020\r¨\u0006\u0012"}, d2 = {"", "T", "", "fileName", "Landroidx/datastore/core/i;", "serializer", "Lc0/b;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "Landroidx/datastore/core/c;", "produceMigrations", "Lio/reactivex/h0;", "scheduler", "Lkotlin/properties/e;", "Landroidx/datastore/rxjava2/RxDataStore;", "a", "datastore-rxjava2_release"}, k = 2, mv = {1, 5, 1})
public final class RxDataStoreDelegateKt {
    @NotNull
    public static final <T> e<Context, RxDataStore<T>> a(@NotNull String str, @NotNull i<T> iVar, @Nullable b<T> bVar, @NotNull l<? super Context, ? extends List<? extends c<T>>> lVar, @NotNull h0 h0Var) {
        f0.p(str, "fileName");
        f0.p(iVar, "serializer");
        f0.p(lVar, "produceMigrations");
        f0.p(h0Var, "scheduler");
        return new RxDataStoreSingletonDelegate(str, iVar, bVar, lVar, h0Var);
    }

    public static /* synthetic */ e b(String str, i iVar, b bVar, l lVar, h0 h0Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bVar = null;
        }
        if ((i10 & 8) != 0) {
            lVar = RxDataStoreDelegateKt$rxDataStore$1.f10977a;
        }
        if ((i10 & 16) != 0) {
            h0Var = io.reactivex.schedulers.b.d();
            f0.o(h0Var, "io()");
        }
        return a(str, iVar, bVar, lVar, h0Var);
    }
}
