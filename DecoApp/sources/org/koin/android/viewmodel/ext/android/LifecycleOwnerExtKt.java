package org.koin.android.viewmodel.ext.android;

import android.content.ComponentCallbacks;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.u0;
import androidx.lifecycle.x;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.android.viewmodel.ViewModelResolutionKt;
import org.koin.android.viewmodel.c;
import org.koin.core.Koin;
import up.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aL\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t\u001aC\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\n\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tH\b\u001a\f\u0010\u000f\u001a\u00020\u000e*\u00020\u0002H\u0002\u001aM\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aD\u0010\u0010\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\n\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tH\b¢\u0006\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Landroidx/lifecycle/x;", "Lkotlin/reflect/d;", "clazz", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/p;", "f", "g", "Lorg/koin/core/Koin;", "a", "getViewModel", "(Landroid/arch/lifecycle/LifecycleOwner;Lkotlin/reflect/d;Lup/a;Lgm/a;)Landroid/arch/lifecycle/ViewModel;", "(Landroid/arch/lifecycle/LifecycleOwner;Lup/a;Lgm/a;)Landroid/arch/lifecycle/ViewModel;", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class LifecycleOwnerExtKt {
    private static final Koin a(@NotNull x xVar) {
        if (xVar != null) {
            return ComponentCallbackExtKt.e((ComponentCallbacks) xVar);
        }
        throw new TypeCastException("null cannot be cast to non-null type android.content.ComponentCallbacks");
    }

    @NotNull
    public static final <T extends u0> T b(@NotNull x xVar, @NotNull d<T> dVar, @Nullable a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(xVar, "$this$getViewModel");
        f0.q(dVar, "clazz");
        return ViewModelResolutionKt.c(a(xVar), new c(dVar, xVar, aVar, (gm.a) null, aVar2, 8, (u) null));
    }

    private static final <T extends u0> T c(@NotNull x xVar, a aVar, gm.a<tp.a> aVar2) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return b(xVar, n0.d(u0.class), aVar, aVar2);
    }

    @NotNull
    public static /* synthetic */ u0 d(x xVar, d dVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        return b(xVar, dVar, aVar, aVar2);
    }

    static /* synthetic */ u0 e(x xVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return b(xVar, n0.d(u0.class), aVar, aVar2);
    }

    @NotNull
    public static final <T extends u0> p<T> f(@NotNull x xVar, @NotNull d<T> dVar, @Nullable a aVar, @Nullable gm.a<tp.a> aVar2) {
        f0.q(xVar, "$this$viewModel");
        f0.q(dVar, "clazz");
        return r.a(new LifecycleOwnerExtKt$viewModel$1(xVar, dVar, aVar, aVar2));
    }

    private static final <T extends u0> p<T> g(@NotNull x xVar, a aVar, gm.a<tp.a> aVar2) {
        f0.w();
        return r.a(new LifecycleOwnerExtKt$viewModel$2(xVar, aVar, aVar2));
    }

    @NotNull
    public static /* synthetic */ p h(x xVar, d dVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        return f(xVar, dVar, aVar, aVar2);
    }

    static /* synthetic */ p i(x xVar, a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        f0.w();
        return r.a(new LifecycleOwnerExtKt$viewModel$2(xVar, aVar, aVar2));
    }
}
