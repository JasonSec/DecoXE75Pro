package org.koin.android.viewmodel.ext.android;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.u0;
import androidx.lifecycle.x;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.android.viewmodel.c;
import org.koin.android.viewmodel.e;
import org.koin.core.scope.Scope;
import up.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aT\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000b\u001aK\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\n\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\b\u001aU\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\u0010\u0010\u0011\u001aL\u0010\u0010\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\n\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\b¢\u0006\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Lorg/koin/core/scope/Scope;", "Landroidx/lifecycle/x;", "owner", "Lkotlin/reflect/d;", "clazz", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/p;", "e", "f", "getViewModel", "(Lorg/koin/core/scope/Scope;Landroid/arch/lifecycle/LifecycleOwner;Lkotlin/reflect/d;Lup/a;Lgm/a;)Landroid/arch/lifecycle/ViewModel;", "(Lorg/koin/core/scope/Scope;Landroid/arch/lifecycle/LifecycleOwner;Lup/a;Lgm/a;)Landroid/arch/lifecycle/ViewModel;", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class ScopeExtKt {
    @NotNull
    public static final <T extends u0> T a(@NotNull Scope scope, @NotNull x xVar, @NotNull d<T> dVar, @Nullable a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(scope, "$this$getViewModel");
        f0.q(xVar, "owner");
        f0.q(dVar, "clazz");
        return e.a(scope, new c(dVar, xVar, aVar, (gm.a) null, aVar2, 8, (u) null));
    }

    private static final <T extends u0> T b(@NotNull Scope scope, x xVar, a aVar, gm.a<tp.a> aVar2) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return a(scope, xVar, n0.d(u0.class), aVar, aVar2);
    }

    @NotNull
    public static /* synthetic */ u0 c(Scope scope, x xVar, d dVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        if ((i10 & 8) != 0) {
            aVar2 = null;
        }
        return a(scope, xVar, dVar, aVar, aVar2);
    }

    static /* synthetic */ u0 d(Scope scope, x xVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return a(scope, xVar, n0.d(u0.class), aVar, aVar2);
    }

    @NotNull
    public static final <T extends u0> p<T> e(@NotNull Scope scope, @NotNull x xVar, @NotNull d<T> dVar, @Nullable a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(scope, "$this$viewModel");
        f0.q(xVar, "owner");
        f0.q(dVar, "clazz");
        return r.a(new ScopeExtKt$viewModel$1(scope, xVar, dVar, aVar, aVar2));
    }

    private static final <T extends u0> p<T> f(@NotNull Scope scope, x xVar, a aVar, gm.a<tp.a> aVar2) {
        f0.w();
        return r.a(new ScopeExtKt$viewModel$2(scope, xVar, aVar, aVar2));
    }

    @NotNull
    public static /* synthetic */ p g(Scope scope, x xVar, d dVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        if ((i10 & 8) != 0) {
            aVar2 = null;
        }
        return e(scope, xVar, dVar, aVar, aVar2);
    }

    static /* synthetic */ p h(Scope scope, x xVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        f0.w();
        return r.a(new ScopeExtKt$viewModel$2(scope, xVar, aVar, aVar2));
    }
}
