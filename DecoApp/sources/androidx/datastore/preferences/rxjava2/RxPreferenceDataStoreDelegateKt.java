package androidx.datastore.preferences.rxjava2;

import android.content.Context;
import androidx.datastore.core.c;
import androidx.datastore.preferences.core.a;
import androidx.datastore.rxjava2.RxDataStore;
import c0.b;
import gm.l;
import io.reactivex.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.properties.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a^\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n¨\u0006\u000f"}, d2 = {"", "name", "Lc0/b;", "Landroidx/datastore/preferences/core/a;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "Landroidx/datastore/core/c;", "produceMigrations", "Lio/reactivex/h0;", "scheduler", "Lkotlin/properties/e;", "Landroidx/datastore/rxjava2/RxDataStore;", "a", "datastore-preferences-rxjava2_release"}, k = 2, mv = {1, 5, 1})
public final class RxPreferenceDataStoreDelegateKt {
    @NotNull
    public static final e<Context, RxDataStore<a>> a(@NotNull String str, @Nullable b<a> bVar, @NotNull l<? super Context, ? extends List<? extends c<a>>> lVar, @NotNull h0 h0Var) {
        f0.p(str, "name");
        f0.p(lVar, "produceMigrations");
        f0.p(h0Var, "scheduler");
        return new b(str, bVar, lVar, h0Var);
    }

    public static /* synthetic */ e b(String str, b bVar, l lVar, h0 h0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            lVar = RxPreferenceDataStoreDelegateKt$rxPreferencesDataStore$1.f10959a;
        }
        if ((i10 & 8) != 0) {
            h0Var = io.reactivex.schedulers.b.d();
            f0.o(h0Var, "io()");
        }
        return a(str, bVar, lVar, h0Var);
    }
}
