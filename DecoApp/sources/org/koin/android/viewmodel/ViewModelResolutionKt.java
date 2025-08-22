package org.koin.android.viewmodel;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b1;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x;
import androidx.lifecycle.z0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.logger.Level;
import org.koin.core.scope.Scope;
import sp.b;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u001a*\u0010\n\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u001a)\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Landroidx/lifecycle/x;", "Lorg/koin/android/viewmodel/c;", "parameters", "Landroidx/lifecycle/z0;", "d", "Lorg/koin/core/scope/Scope;", "vmStore", "Landroidx/lifecycle/w0;", "a", "getInstance", "(Landroid/arch/lifecycle/ViewModelProvider;Lorg/koin/android/viewmodel/c;)Landroid/arch/lifecycle/ViewModel;", "Lorg/koin/core/Koin;", "getViewModel", "(Lorg/koin/core/Koin;Lorg/koin/android/viewmodel/c;)Landroid/arch/lifecycle/ViewModel;", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class ViewModelResolutionKt {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"org/koin/android/viewmodel/ViewModelResolutionKt$a", "Landroidx/lifecycle/w0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroid/arch/lifecycle/ViewModel;", "koin-android-viewmodel_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements w0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Scope f103479b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f103480c;

        a(Scope scope, c cVar) {
            this.f103479b = scope;
            this.f103480c = cVar;
        }

        @NotNull
        public <T extends u0> T a(@NotNull Class<T> cls) {
            f0.q(cls, "modelClass");
            return (u0) this.f103479b.t(this.f103480c.a(), this.f103480c.e(), this.f103480c.d());
        }
    }

    @NotNull
    public static final <T extends u0> w0 a(@NotNull Scope scope, @NotNull z0 z0Var, @NotNull c<T> cVar) {
        f0.q(scope, "$this$createViewModelProvider");
        f0.q(z0Var, "vmStore");
        f0.q(cVar, "parameters");
        return new w0(z0Var, (w0.b) new a(scope, cVar));
    }

    @NotNull
    public static final <T extends u0> T b(@NotNull w0 w0Var, @NotNull c<T> cVar) {
        f0.q(w0Var, "$this$getInstance");
        f0.q(cVar, "parameters");
        Class<T> e10 = fm.a.e(cVar.a());
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG)) {
            aVar.b().a("!- ViewModelProvider getting instance");
            Pair a10 = wp.a.a(new ViewModelResolutionKt$getInstance$1(w0Var, cVar, e10));
            T t10 = (u0) a10.component1();
            double doubleValue = ((Number) a10.component2()).doubleValue();
            b b10 = aVar.b();
            b10.a("!- ViewModelProvider got instance in " + doubleValue);
            f0.h(t10, "instance");
            return t10;
        }
        T b11 = cVar.e() != null ? w0Var.b(cVar.e().toString(), e10) : w0Var.a(e10);
        f0.h(b11, "if (parameters.qualifier….get(javaClass)\n        }");
        return b11;
    }

    @NotNull
    public static final <T extends u0> T c(@NotNull Koin koin, @NotNull c<T> cVar) {
        f0.q(koin, "$this$getViewModel");
        f0.q(cVar, "parameters");
        return b(a(koin.y(), d(cVar.c(), cVar), cVar), cVar);
    }

    @NotNull
    public static final <T extends u0> z0 d(@NotNull x xVar, @NotNull c<T> cVar) {
        z0 a10;
        f0.q(xVar, "$this$getViewModelStore");
        f0.q(cVar, "parameters");
        if (cVar.b() != null) {
            z0 viewModelStore = cVar.b().invoke().getViewModelStore();
            f0.h(viewModelStore, "parameters.from.invoke().viewModelStore");
            return viewModelStore;
        }
        if (xVar instanceof FragmentActivity) {
            a10 = b1.b((FragmentActivity) xVar);
        } else if (xVar instanceof Fragment) {
            a10 = b1.a((Fragment) xVar);
        } else {
            throw new IllegalStateException(("Can't getByClass ViewModel '" + cVar.a() + "' on " + xVar + " - Is not a FragmentActivity nor a Fragment neither a valid ViewModelStoreOwner").toString());
        }
        f0.h(a10, "ViewModelStores.of(this)");
        return a10;
    }
}
