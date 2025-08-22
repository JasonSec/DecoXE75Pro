package org.koin.android.viewmodel.ext.android;

import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.android.viewmodel.ViewModelResolutionKt;
import org.koin.android.viewmodel.c;
import up.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aW\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\n\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0016\b\n\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\u0004\u0018\u0001`\nH\b\u001a`\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\u0004\u0018\u0001`\n\u001aa\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\u0004\u0018\u0001`\n¢\u0006\u0004\b\u0011\u0010\u0012\u001aX\u0010\u0011\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\n\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u00072\u0016\b\n\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005j\u0004\u0018\u0001`\nH\b¢\u0006\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Landroidx/fragment/app/Fragment;", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Landroidx/lifecycle/a1;", "Lorg/koin/android/viewmodel/ViewModelStoreOwnerDefinition;", "from", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/p;", "f", "Lkotlin/reflect/d;", "clazz", "e", "getSharedViewModel", "(Landroid/support/v4/app/Fragment;Lkotlin/reflect/d;Lup/a;Lgm/a;Lgm/a;)Landroid/arch/lifecycle/ViewModel;", "(Landroid/support/v4/app/Fragment;Lup/a;Lgm/a;Lgm/a;)Landroid/arch/lifecycle/ViewModel;", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class FragmentExtKt {
    @NotNull
    public static final <T extends u0> T a(@NotNull Fragment fragment, @NotNull d<T> dVar, @Nullable a aVar, @NotNull gm.a<? extends a1> aVar2, @Nullable gm.a<tp.a> aVar3) {
        f0.q(fragment, "$this$getSharedViewModel");
        f0.q(dVar, "clazz");
        f0.q(aVar2, "from");
        return ViewModelResolutionKt.c(ComponentCallbackExtKt.e(fragment), new c(dVar, fragment, aVar, aVar2, aVar3));
    }

    private static final <T extends u0> T b(@NotNull Fragment fragment, a aVar, gm.a<? extends a1> aVar2, gm.a<tp.a> aVar3) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return a(fragment, n0.d(u0.class), aVar, aVar2, aVar3);
    }

    @NotNull
    public static /* synthetic */ u0 c(Fragment fragment, d dVar, a aVar, gm.a aVar2, gm.a aVar3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = new FragmentExtKt$getSharedViewModel$2(fragment);
        }
        if ((i10 & 8) != 0) {
            aVar3 = null;
        }
        return a(fragment, dVar, aVar, aVar2, aVar3);
    }

    static /* synthetic */ u0 d(Fragment fragment, a aVar, gm.a aVar2, gm.a aVar3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = new FragmentExtKt$getSharedViewModel$1(fragment);
        }
        if ((i10 & 4) != 0) {
            aVar3 = null;
        }
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return a(fragment, n0.d(u0.class), aVar, aVar2, aVar3);
    }

    @NotNull
    public static final <T extends u0> p<T> e(@NotNull Fragment fragment, @NotNull d<T> dVar, @Nullable a aVar, @NotNull gm.a<? extends a1> aVar2, @Nullable gm.a<tp.a> aVar3) {
        f0.q(fragment, "$this$sharedViewModel");
        f0.q(dVar, "clazz");
        f0.q(aVar2, "from");
        return r.a(new FragmentExtKt$sharedViewModel$4(fragment, dVar, aVar, aVar2, aVar3));
    }

    private static final <T extends u0> p<T> f(@NotNull Fragment fragment, a aVar, gm.a<? extends a1> aVar2, gm.a<tp.a> aVar3) {
        f0.w();
        return r.a(new FragmentExtKt$sharedViewModel$2(fragment, aVar, aVar2, aVar3));
    }

    @NotNull
    public static /* synthetic */ p g(Fragment fragment, d dVar, a aVar, gm.a aVar2, gm.a aVar3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = new FragmentExtKt$sharedViewModel$3(fragment);
        }
        if ((i10 & 8) != 0) {
            aVar3 = null;
        }
        return e(fragment, dVar, aVar, aVar2, aVar3);
    }

    static /* synthetic */ p h(Fragment fragment, a aVar, gm.a aVar2, gm.a aVar3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = new FragmentExtKt$sharedViewModel$1(fragment);
        }
        if ((i10 & 4) != 0) {
            aVar3 = null;
        }
        f0.w();
        return r.a(new FragmentExtKt$sharedViewModel$2(fragment, aVar, aVar2, aVar3));
    }
}
