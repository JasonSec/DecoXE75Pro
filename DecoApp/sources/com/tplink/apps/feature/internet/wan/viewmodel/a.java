package com.tplink.apps.feature.internet.wan.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0005\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0003J\u0006\u0010\u0007\u001a\u00020\u0003J\u0006\u0010\b\u001a\u00020\u0003J\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\u0003J\u0006\u0010\u000b\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\u0003J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0004X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/internet/wan/viewmodel/a;", "T", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "i", "o", "n", "l", "j", "m", "k", "q", "p", "Landroidx/lifecycle/LiveData;", "h", "Lv4/a;", "c", "Lv4/a;", "internetConnectionRepository", "Landroidx/lifecycle/d0;", "d", "Landroidx/lifecycle/d0;", "g", "()Landroidx/lifecycle/d0;", "mWanLiveData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lv4/a;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public abstract class a<T> extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final v4.a f31642c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d0<T> f31643d = new d0<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull m0 m0Var, @NotNull v4.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "internetConnectionRepository");
        this.f31642c = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final d0<T> g() {
        return this.f31643d;
    }

    @NotNull
    public final LiveData<T> h() {
        return this.f31643d;
    }

    public final boolean i() {
        return this.f31642c.E();
    }

    public final boolean j() {
        return this.f31642c.P();
    }

    public final boolean k() {
        return this.f31642c.q();
    }

    public final boolean l() {
        return this.f31642c.z();
    }

    public final boolean m() {
        return this.f31642c.S();
    }

    public final boolean n() {
        return this.f31642c.u();
    }

    public final boolean o() {
        return this.f31642c.l();
    }

    public final boolean p() {
        return this.f31642c.b();
    }

    public final boolean q() {
        return this.f31642c.c();
    }
}
