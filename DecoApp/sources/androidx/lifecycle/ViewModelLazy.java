package androidx.lifecycle;

import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BC\b\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0018\u0010\u0017\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00028\u00008VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/ViewModelLazy;", "Landroidx/lifecycle/u0;", "VM", "Lkotlin/p;", "", "isInitialized", "Lkotlin/reflect/d;", "a", "Lkotlin/reflect/d;", "viewModelClass", "Lkotlin/Function0;", "Landroidx/lifecycle/z0;", "b", "Lgm/a;", "storeProducer", "Landroidx/lifecycle/w0$b;", "c", "factoryProducer", "Ly0/a;", "d", "extrasProducer", "e", "Landroidx/lifecycle/u0;", "cached", "()Landroidx/lifecycle/u0;", "value", "<init>", "(Lkotlin/reflect/d;Lgm/a;Lgm/a;Lgm/a;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
public final class ViewModelLazy<VM extends u0> implements p<VM> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<VM> f11941a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a<z0> f11942b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a<w0.b> f11943c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a<y0.a> f11944d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private VM f11945e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ViewModelLazy(@NotNull d<VM> dVar, @NotNull a<? extends z0> aVar, @NotNull a<? extends w0.b> aVar2) {
        this(dVar, aVar, aVar2, (a) null, 8, (u) null);
        f0.p(dVar, "viewModelClass");
        f0.p(aVar, "storeProducer");
        f0.p(aVar2, "factoryProducer");
    }

    @JvmOverloads
    public ViewModelLazy(@NotNull d<VM> dVar, @NotNull a<? extends z0> aVar, @NotNull a<? extends w0.b> aVar2, @NotNull a<? extends y0.a> aVar3) {
        f0.p(dVar, "viewModelClass");
        f0.p(aVar, "storeProducer");
        f0.p(aVar2, "factoryProducer");
        f0.p(aVar3, "extrasProducer");
        this.f11941a = dVar;
        this.f11942b = aVar;
        this.f11943c = aVar2;
        this.f11944d = aVar3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModelLazy(d dVar, a aVar, a aVar2, a aVar3, int i10, u uVar) {
        this(dVar, aVar, aVar2, (i10 & 8) != 0 ? AnonymousClass1.f11946a : aVar3);
    }

    @NotNull
    /* renamed from: a */
    public VM getValue() {
        VM vm2 = this.f11945e;
        if (vm2 != null) {
            return vm2;
        }
        VM a10 = new w0(this.f11942b.invoke(), this.f11943c.invoke(), this.f11944d.invoke()).a(fm.a.e(this.f11941a));
        this.f11945e = a10;
        return a10;
    }

    public boolean isInitialized() {
        return this.f11945e != null;
    }
}
