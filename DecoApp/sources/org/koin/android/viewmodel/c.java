package org.koin.android.viewmodel;

import androidx.lifecycle.a1;
import androidx.lifecycle.x;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import up.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001BY\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\r\u001a\u00020\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\u0004\u0018\u0001`\u0016\u0012\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\u0004\u0018\u0001`\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\u0004\u0018\u0001`\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\t\u0010\u0019R%\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0014j\u0004\u0018\u0001`\u001c8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006 "}, d2 = {"Lorg/koin/android/viewmodel/c;", "", "T", "Lkotlin/reflect/d;", "a", "Lkotlin/reflect/d;", "()Lkotlin/reflect/d;", "clazz", "Landroidx/lifecycle/x;", "b", "Landroidx/lifecycle/x;", "getOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "owner", "Lup/a;", "c", "Lup/a;", "e", "()Lup/a;", "qualifier", "Lkotlin/Function0;", "Landroidx/lifecycle/a1;", "Lorg/koin/android/viewmodel/ViewModelStoreOwnerDefinition;", "d", "Lgm/a;", "()Lgm/a;", "from", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "<init>", "(Lkotlin/reflect/d;Landroid/arch/lifecycle/LifecycleOwner;Lup/a;Lgm/a;Lgm/a;)V", "koin-android-viewmodel_release"}, k = 1, mv = {1, 4, 0})
public final class c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f103488a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final x f103489b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final a f103490c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final gm.a<a1> f103491d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final gm.a<tp.a> f103492e;

    public c(@NotNull d<T> dVar, @NotNull x xVar, @Nullable a aVar, @Nullable gm.a<? extends a1> aVar2, @Nullable gm.a<tp.a> aVar3) {
        f0.q(dVar, "clazz");
        f0.q(xVar, "owner");
        this.f103488a = dVar;
        this.f103489b = xVar;
        this.f103490c = aVar;
        this.f103491d = aVar2;
        this.f103492e = aVar3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(d dVar, x xVar, a aVar, gm.a aVar2, gm.a aVar3, int i10, u uVar) {
        this(dVar, xVar, (i10 & 4) != 0 ? null : aVar, (i10 & 8) != 0 ? null : aVar2, (i10 & 16) != 0 ? null : aVar3);
    }

    @NotNull
    public final d<T> a() {
        return this.f103488a;
    }

    @Nullable
    public final gm.a<a1> b() {
        return this.f103491d;
    }

    @NotNull
    public final x c() {
        return this.f103489b;
    }

    @Nullable
    public final gm.a<tp.a> d() {
        return this.f103492e;
    }

    @Nullable
    public final a e() {
        return this.f103490c;
    }
}
